package com.team.cookly;

import static android.view.View.GONE;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.cloudinary.android.MediaManager;
import com.cloudinary.android.callback.ErrorInfo;
import com.cloudinary.android.callback.UploadCallback;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.team.cookly.databinding.ActivityAddRecipeBinding;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AddRecipeActivity extends AppCompatActivity {
    private ActivityAddRecipeBinding binding;
    private Uri imageUri = null;
    private static final String UPLOAD_PRESET = "unsigned_recipes";
    private final FirebaseFirestore firestore = FirebaseFirestore.getInstance();
    private final FirebaseAuth auth = FirebaseAuth.getInstance();

    private final ActivityResultLauncher<String> launcher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    imageUri = uri;
                    //وضع معاينة الصورة وحذف صورة السحابة للرفع والنص الإرشادي
                    binding.imgRecipe.setImageURI(uri);
                    binding.clTapToAddPhoto.setVisibility(View.GONE);
                }
            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddRecipeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (auth.getCurrentUser() == null) {
            Toast.makeText(this, "Please sign in first", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        String[] categories = getResources().getStringArray(R.array.recipe_categories);
        binding.actvCategory.setAdapter(
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, categories));

        binding.ivClose.setOnClickListener(v -> finish());
        binding.layoutPickImage.setOnClickListener(v -> launcher.launch("image/*"));
        binding.btnSave.setOnClickListener(v->{onSaveClicked();});
    }

    private void onSaveClicked() {
        String title = binding.etTitle.getText().toString().trim();
        String category = binding.actvCategory.getText().toString().trim();
        String ingredients = binding.etIngredients.getText().toString().trim();
        String steps = binding.etSteps.getText().toString().trim();
        String videoUrl = binding.etVideo.getText().toString().trim();

        if (!isInputValid(title, category, ingredients, steps, videoUrl)) {
            return;
        }

        FirebaseUser user = auth.getCurrentUser();
        Map<String, Object> recipe = new HashMap<>();
        recipe.put("id", UUID.randomUUID().toString());
        recipe.put("title", title);
        recipe.put("category", category);
        recipe.put("ingredients", ingredients);
        recipe.put("steps", steps);
        recipe.put("videoUrl", videoUrl);
        recipe.put("creatorId", user.getUid());
        recipe.put("timestamp", System.currentTimeMillis());

        setLoading(true);
        loadCreatorName(user.getUid(), recipe);
    }

    //دالة التحقق من المدخلات
    private boolean isInputValid(String title, String category, String ingredients,
                                 String steps, String videoUrl) {
        binding.tilTitle.setError(null);
        binding.tilCategory.setError(null);
        binding.tilIngredients.setError(null);
        binding.tilSteps.setError(null);
        binding.tilVideo.setError(null);

        if (imageUri == null) {
            Toast.makeText(this, "Please add a photo", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!RecipeValidator.isValidTitle(title)) {
            binding.tilTitle.setError("Title must be 3 to 60 characters");
            return false;
        }
        if (!RecipeValidator.isValidCategory(category)) {
            binding.tilCategory.setError("Choose a category");
            return false;
        }
        if (!RecipeValidator.isValidIngredients(ingredients)) {
            binding.tilIngredients.setError("Ingredients are required");
            return false;
        }
        if (!RecipeValidator.isValidSteps(steps)) {
            binding.tilSteps.setError("Steps are required");
            return false;
        }
        if (!VideoLinkValidator.isValidVideoLink(videoUrl)) {
            binding.tilVideo.setError("Enter a valid YouTube link");
            return false;
        }
        return true;
    }

//جلب إسم صاحب الوصفة لرفعه ضمن بيانات الوصفة لعرضه في شاشة التفاصيل
    private void loadCreatorName(String userId, Map<String, Object> recipe) {
        firestore.collection("users").document(userId).get()
                .addOnSuccessListener(document -> {
                    String name = document.getString("name");
                    if (name == null) {
                        showError("Could not read your profile");
                        return;
                    }
                    recipe.put("creatorName", name);
                    uploadImage(recipe);
                })
                .addOnFailureListener(e -> showError("Could not read your profile"));
    }
    private void uploadImage(Map<String, Object> recipe) {
        MediaManager.get().upload(imageUri)
                .unsigned(UPLOAD_PRESET)
                .callback(new UploadCallback() {
                    @Override public void onStart(String requestId) { }
                    @Override public void onProgress(String requestId, long bytes, long totalBytes) { }
                    @Override public void onReschedule(String requestId, ErrorInfo error) { }

                    @Override
                    public void onSuccess(String requestId, Map resultData) {
                        recipe.put("recipeImageUrl", (String) resultData.get("secure_url"));
                        saveRecipe(recipe);
                    }

                    @Override
                    public void onError(String requestId, ErrorInfo error) {
                        showError("Photo upload failed. Please try again.");
                    }
                }).dispatch();
    }

    private void saveRecipe(Map<String, Object> recipe) {
        String recipeId = (String) recipe.get("id");
        firestore.collection("recipes").document(recipeId).set(recipe)
                .addOnSuccessListener(v -> {
                    setLoading(false);
                    Toast.makeText(this, "Recipe shared successfully", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> showError("Could not save the recipe. Please try again."));
    }

    private void setLoading(boolean loading) {
        binding.progressBar.setVisibility(loading ? View.VISIBLE : GONE);
        binding.btnSave.setEnabled(!loading);
    }

    private void showError(String message) {
        setLoading(false);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

}