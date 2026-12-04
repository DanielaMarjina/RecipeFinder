package com.prt.recipefinder.models;

import java.util.List;

public class Recipe {

    private String title;
    private List<Ingredient> ingredients;
    private String instructions;
    private int preparationTime;
    private int servings;
    private String category;

    public Recipe(String title, List<Ingredient> ingredients,
                  String instructions, int preparationTime,
                  int servings, String category) {
        this.title = title;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.preparationTime = preparationTime;
        this.servings = servings;
        this.category = category;
    }

    public Recipe() {
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public String getInstructions() {
        return instructions;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public int getServings() {
        return servings;
    }

    public String getCategory() {
        return category;
    }
}
