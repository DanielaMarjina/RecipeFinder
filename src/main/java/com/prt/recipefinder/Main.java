package com.prt.recipefinder;

import com.prt.recipefinder.data.RecipeLoader;
import com.prt.recipefinder.models.Ingredient;
import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.*;
import com.prt.recipefinder.service.RecipeService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to RecipeFinder!");

        List<Recipe> recipes=RecipeLoader.loadRecipes();
        RecipeService service=new RecipeService(recipes);
//        List<Recipe> results = service.filterByMaxPreparationTime(30);
//
//        for (Recipe recipe : results) {
//            System.out.println(
//                    recipe.getTitle() + " - " +
//                            recipe.getPreparationTime() + " minute"
//            );
//        }

//        List<Recipe> results = service.sortByPreparationTime();
//
//        for (Recipe recipe : results) {
//            System.out.println(
//                    recipe.getTitle() + " - " +
//                            recipe.getPreparationTime() + " minute"
//            );
//        }

//        List<Recipe> results = service.getAllRecipes();
//
//        for (Recipe recipe : results) {
//            System.out.println(
//                    recipe.getTitle() + " - " +
//                            recipe.getPreparationTime() + " minute"
//            );
//        }

//        Recipe recipe = service.findByTitle("paste cu pui si smantana");
//
//        if (recipe != null) {
//            System.out.println(recipe.getTitle());
//        } else {
//            System.out.println("Recipe not found!");
//        }

        String content = RecipeTextAnalyzer.readFile("sample-recipe.txt");

        RecipeTextAnalyzer.analyzeRecipe(content);


    }
}