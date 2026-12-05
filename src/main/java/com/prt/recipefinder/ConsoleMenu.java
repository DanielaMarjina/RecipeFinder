package com.prt.recipefinder;

import com.prt.recipefinder.models.Ingredient;
import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.RecipeTextAnalyzer;
import com.prt.recipefinder.service.RecipeService;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner;
    private final RecipeService recipeService;

    public ConsoleMenu(RecipeService recipeService) {
        this.scanner = new Scanner(System.in);
        this.recipeService = recipeService;
    }

    public void showMenu() {
        System.out.println("\n===== RECIPE FINDER =====");
        System.out.println("1. Search recipes by ingredients");
        System.out.println("2. Browse all recipes");
        System.out.println("3. Filter recipes by preparation time");
        System.out.println("4. Sort recipes by preparation time");
        System.out.println("5. View recipe details");
        System.out.println("6. Analyze recipe from TXT file");
        System.out.println("0. Exit");
        System.out.print("\nChoose an option: ");
    }

    public void start() {

        int option;

        do {
            showMenu();

            option = readInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> searchRecipes();
                case 2 -> browseAllRecipes();
                case 3 -> filterRecipes();
                case 4 -> sortRecipes();
                case 5 -> viewRecipeDetails();
                case 6 -> analyzeRecipesFromFile();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option!");
            }

        } while (option != 0);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.nextLine();
        }

        return scanner.nextInt();
    }

    private void searchRecipes() {
        System.out.print("Enter available ingredients (separated by comma): ");
        String input = scanner.nextLine();

        List<String> ingredients = List.of(input.split(","))
                .stream()
                .map(String::trim)
                .toList();

        System.out.println("\n1. Recipes containing ANY ingredient");
        System.out.println("2. Recipes containing ALL ingredients");
        System.out.print("Choose search mode: ");

        int mode = readInt();
        scanner.nextLine();

        List<Recipe> results;

        if (mode == 1) {
            results = recipeService.searchByAnyIngredient(ingredients);
        } else if (mode == 2) {
            results = recipeService.searchByAllIngredients(ingredients);
        } else {
            System.out.println("Invalid search mode!");
            return;
        }

        if (results.isEmpty()) {
            System.out.println("No recipes found!");
            return;
        }

        System.out.println("\nMatching recipes:");

        for (Recipe recipe : results) {
            System.out.println("- " + recipe.getTitle()
                    + " (" + recipe.getPreparationTime() + " minutes)");
        }
    }

    private void browseAllRecipes() {
        List<Recipe> recipes = recipeService.getAllRecipes();

        System.out.println("\n===== ALL RECIPES =====");

        for (Recipe recipe : recipes) {
            System.out.println(
                    recipe.getTitle() + " - " +
                            recipe.getPreparationTime() + " minutes"
            );
        }

        System.out.println("\nTotal recipes: " + recipes.size());
    }


    private void filterRecipes() {
        System.out.print("Enter maximum preparation time (minutes): ");
        int maxMinutes = readInt();
        scanner.nextLine();

        List<Recipe> results =
                recipeService.filterByMaxPreparationTime(maxMinutes);

        if (results.isEmpty()) {
            System.out.println("No recipes found!");
            return;
        }

        System.out.println("\n===== FILTERED RECIPES =====");

        for (Recipe recipe : results) {
            System.out.println(recipe.getTitle() + " - "
                    + recipe.getPreparationTime() + " minutes");
        }
    }

    private void sortRecipes() {
        List<Recipe> results = recipeService.sortByPreparationTime();

        System.out.println("\n===== RECIPES SORTED BY TIME =====");

        for (Recipe recipe : results) {
            System.out.println(recipe.getTitle() + " - "
                    + recipe.getPreparationTime() + " minutes");
        }
    }

    private void viewRecipeDetails() {
        System.out.print("Enter recipe title: ");
        String title = scanner.nextLine();

        Recipe recipe = recipeService.findByTitle(title);

        if (recipe == null) {
            System.out.println("Recipe not found!");
            return;
        }

        System.out.println("\n===== RECIPE DETAILS =====");
        System.out.println("Title: " + recipe.getTitle());
        System.out.println("Category: " + recipe.getCategory());
        System.out.println("Preparation time: "
                + recipe.getPreparationTime() + " minutes");
        System.out.println("Servings: " + recipe.getServings());

        System.out.println("\nIngredients:");

        for (Ingredient ingredient : recipe.getIngredients()) {
            System.out.println("- " + ingredient.getName()
                    + ": " + ingredient.getQuantity()
                    + " " + ingredient.getUnit());
        }

        System.out.println("\nInstructions:");
        System.out.println(recipe.getInstructions());
    }

    private void analyzeRecipesFromFile() {
        System.out.print("Enter TXT file name: ");
        String fileName = scanner.nextLine();

        try {
            String content = RecipeTextAnalyzer.readFile(fileName);
            RecipeTextAnalyzer.analyzeRecipes(content);
        } catch (RuntimeException e) {
            System.out.println("Could not analyze recipe: " + e.getMessage());
        }
    }


}