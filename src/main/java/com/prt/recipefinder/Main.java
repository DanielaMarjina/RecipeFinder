package com.prt.recipefinder;

import com.prt.recipefinder.data.RecipeLoader;
import com.prt.recipefinder.models.Ingredient;
import com.prt.recipefinder.models.Recipe;
import com.prt.recipefinder.parsers.IngredientNameParser;
import com.prt.recipefinder.parsers.IngredientParser;
import com.prt.recipefinder.parsers.RecipeParser;
import com.prt.recipefinder.parsers.TextNormalizer;
import com.prt.recipefinder.service.RecipeService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to RecipeFinder!");
        String text="Eu am 500 g de pui si 200 g cartofi cu 2 morcovi si am timp 1 ora si 30 minute si vreau sa gatesc la 200 C si vreau 2 portii";
        //System.out.println(IngredientParser.extractQuantity(text));
        //System.out.println(TextNormalizer.normalize("Croșetă    (substantiv feminin) este un ac lung, cu vârful îndoit ca un cârlig."));
        //System.out.println(IngredientParser.extractUnit(text));
        //System.out.println(IngredientNameParser.extractIngredientName(text));
        //System.out.println(RecipeParser.extractPreparationTime(text));
        //System.out.println(RecipeParser.extractTemperature(text));
        //System.out.println(RecipeParser.extractServings(text));
        //System.out.println(IngredientNameParser.extractIngredientNames(text));

        //Ingredient ingredient = IngredientParser.parseIngredient("500 g piept de pui");

//        System.out.println(ingredient.getName());
//        System.out.println(ingredient.getQuantity());
//        System.out.println(ingredient.getUnit());

//        List<String> lines = List.of(
//                "500 g piept de pui",
//                "200 g cartofi",
//                "2 morcovi"
//        );
//
//        List<Ingredient> ingredients = IngredientParser.parseIngredients(lines);
//
//        for (Ingredient ingredient : ingredients) {
//            System.out.println(
//                    ingredient.getName() + " - " +
//                            ingredient.getQuantity() + " " +
//                            ingredient.getUnit()
//            );
//        }

        List<Recipe> recipes = RecipeLoader.loadRecipes();

//        for (Recipe recipe : recipes) {
//            System.out.println(recipe.getTitle());
//        }
        RecipeService service=new RecipeService(recipes);

//        List<String> availableIngredients = List.of("piept de pui");
//
//        List<Recipe> results = service.searchByAnyIngredient(availableIngredients);
//
//        for (Recipe recipe : results) {
//            System.out.println(recipe.getTitle());
//        }

        List<String> availableIngredients = List.of(
                "piept de pui",
                "paste"
        );

        List<Recipe> results = service.searchByAllIngredients(availableIngredients);

        for (Recipe recipe : results) {
            System.out.println(recipe.getTitle());
        }


    }
}