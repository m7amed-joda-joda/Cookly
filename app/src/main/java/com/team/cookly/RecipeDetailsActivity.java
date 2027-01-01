package com.team.cookly;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.team.cookly.databinding.ActivityRecipeDetailsBinding;
import com.team.cookly.model.Recipe;
import com.team.cookly.utils.RecipeFormatter;

public class RecipeDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_RECIPE = "recipe";

    private ActivityRecipeDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityRecipeDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        binding.btnBack.setOnClickListener(v -> finish());

        Recipe recipe = IntentCompat.getSerializableExtra(getIntent(), EXTRA_RECIPE, Recipe.class);
        if (recipe == null) {
            Toast.makeText(this, "Recipe not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        showRecipeDetails(recipe);
    }

    private void showRecipeDetails(Recipe recipe) {
        binding.tvTitle.setText(recipe.getTitle());
        binding.tvCreator.setText(recipe.getCreatorName());
        binding.tvCategory.setText(recipe.getCategory());
        binding.tvIngredients.setText(RecipeFormatter.formatIngredients(recipe.getIngredients()));
        binding.tvSteps.setText(RecipeFormatter.formatSteps(recipe.getSteps()));

        if (recipe.hasImage()) {
            Glide.with(this)
                    .load(recipe.getRecipeImageUrl())
                    .placeholder(R.drawable.img_placeholder)
                    .error(R.drawable.img_placeholder)
                    .into(binding.imgRecipe);
        }
    }
}