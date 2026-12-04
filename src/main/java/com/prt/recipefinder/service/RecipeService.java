package com.prt.recipefinder.service;

import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.TextNormalizer;

import java.util.List;

public class RecipeService {
    private final List<Recipe> recipes;

    public RecipeService(List<Recipe> recipes) {
        this.recipes = recipes;
    }

    public List<Recipe> searchByAnyIngredient(List<String> availableIngredients) {
        return recipes.stream()
                .filter(recipe -> recipe.getIngredients().stream()
                        .anyMatch(ingredient ->
                                availableIngredients.contains(
                                        TextNormalizer.normalize(ingredient.getName())
                                )
                        )
                )
                .toList();
    }

    public List<Recipe> searchByAllIngredients(List<String> availableIngredients) {
        return recipes.stream()
                .filter(recipe -> availableIngredients.stream()
                        .allMatch(searchIngredient ->
                                recipe.getIngredients().stream()
                                        .anyMatch(ingredient ->
                                                TextNormalizer.normalize(ingredient.getName())
                                                        .equals(TextNormalizer.normalize(searchIngredient))
                                        )
                        )
                )
                .toList();
    }
}
