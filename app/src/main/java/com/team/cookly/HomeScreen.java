package com.team.cookly;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.team.cookly.adpter.RecipeAdapter;
import com.team.cookly.databinding.ActivityHomeScreenBinding;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.team.cookly.model.Recipe;
import com.team.cookly.utils.HomeState;
import com.team.cookly.utils.RecipeSorter;

import java.util.ArrayList;
import java.util.List;

public class HomeScreen extends AppCompatActivity {

    private ActivityHomeScreenBinding binding;
    private RecipeAdapter adapter;
    private ListenerRegistration listener;
    private boolean isLoading = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityHomeScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        adapter = new RecipeAdapter(this, new ArrayList<>());
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
        adapter.setOnRecipeClickListener(recipe -> {
            Intent intent = new Intent(this, RecipeDetailsActivity.class);
            intent.putExtra(RecipeDetailsActivity.EXTRA_RECIPE, recipe);
            startActivity(intent);
        });

        updateScreen(0);
        loadRecipes();
        binding.fabAddRecipe.setOnClickListener(v ->
                startActivity(new Intent(this, AddRecipeActivity.class)));
    }

    private void loadRecipes() {
        listener = FirebaseFirestore.getInstance().collection("recipes")
                .addSnapshotListener((snapshot, error) -> {
                    isLoading = false;

                    if (error != null || snapshot == null) {
                        Toast.makeText(this, "Could not load recipes", Toast.LENGTH_SHORT).show();
                        updateScreen(0);
                        return;
                    }

                    List<Recipe> list = new ArrayList<>();
                    for (DocumentSnapshot document : snapshot.getDocuments()) {
                        Recipe recipe = document.toObject(Recipe.class);
                        if (recipe != null) {
                            recipe.setId(document.getId());
                            list.add(recipe);
                        }
                    }

                    RecipeSorter.sortNewestFirst(list);
                    adapter.setRecipes(list);
                    updateScreen(list.size());
                });
    }

    private void updateScreen(int count) {
        binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        binding.layoutEmpty.setVisibility(HomeState.showEmptyMessage(isLoading, count) ? View.VISIBLE : View.GONE);
        binding.recyclerView.setVisibility(HomeState.showList(isLoading, count) ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        if (listener != null) {
            listener.remove();
        }
        super.onDestroy();
    }
}
