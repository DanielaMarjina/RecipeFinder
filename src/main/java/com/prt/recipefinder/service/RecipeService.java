package com.prt.recipefinder.service;

import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.TextNormalizer;

import java.util.List;

public class RecipeService {
    private final List<Recipe> recipes;

    public RecipeService(List<Recipe> recipes) {
        this.recipes = recipes;
    }

    public List<Recipe> getAllRecipes() {
        return recipes;
    }

    public Recipe findByTitle(String title) {

        String normalizedTitle = TextNormalizer.normalize(title);

        return recipes.stream()
                .filter(recipe ->
                        TextNormalizer.normalize(recipe.getTitle())
                                .equals(normalizedTitle)
                )
                .findFirst()
                .orElse(null);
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

    public List<Recipe> filterByMaxPreparationTime(int maxMinutes) {

        return recipes.stream()
                .filter(recipe -> recipe.getPreparationTime() <= maxMinutes)
                .toList();
    }

    public List<Recipe> sortByPreparationTime() {
        return recipes.stream()
                .sorted((recipe1, recipe2) ->
                        Integer.compare(
                                recipe1.getPreparationTime(),
                                recipe2.getPreparationTime()
                        )
                )
                .toList();
    }
}
