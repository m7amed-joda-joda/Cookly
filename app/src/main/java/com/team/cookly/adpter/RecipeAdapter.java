package com.team.cookly.adpter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.team.cookly.R;
import com.team.cookly.databinding.ItemRecipeCardBinding;
import com.team.cookly.model.Recipe;

import java.util.List;
import com.team.cookly.utils.ImageUrlHelper;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private final Context context;
    private List<Recipe> recipes;

    private OnRecipeClickListener listener;

    public interface OnRecipeClickListener {
        void onRecipeClick(Recipe recipe);
    }

    public void setOnRecipeClickListener(OnRecipeClickListener listener) {
        this.listener = listener;
    }
    public RecipeAdapter(Context context, List<Recipe> recipes) {
        this.context = context;
        this.recipes = recipes;
    }


    public void setRecipes(List<Recipe> newRecipes) {
        this.recipes = newRecipes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRecipeCardBinding binding =
                ItemRecipeCardBinding.inflate(LayoutInflater.from(context), parent, false);
        return new RecipeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);

        holder.binding.tvTitle.setText(recipe.getTitle());
        holder.binding.tvCategory.setText(recipe.getCategory());
       holder.binding.tvCreator.setText(recipe.getCreatorName());

        if (recipe.hasImage()) {
            Glide.with(context)
                    .load(ImageUrlHelper.getCardImageUrl(recipe.getRecipeImageUrl()))
                    .placeholder(R.drawable.img_placeholder)
                    .error(R.drawable.img_placeholder)
                    .into(holder.binding.imgRecipe);
        } else {
            holder.binding.imgRecipe.setImageResource(R.drawable.img_placeholder);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRecipeClick(recipe);
            }
        });

    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        final ItemRecipeCardBinding binding;

        public RecipeViewHolder(ItemRecipeCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}