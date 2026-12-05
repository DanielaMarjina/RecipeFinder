package com.prt.recipefinder;

import com.prt.recipefinder.data.RecipeLoader;
import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.*;
import com.prt.recipefinder.service.RecipeService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Recipe> recipes = RecipeLoader.loadRecipes();
        RecipeService service = new RecipeService(recipes);
        ConsoleMenu menu = new ConsoleMenu(service);
        menu.start();
    }
}