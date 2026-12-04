
package com.prt.recipefinder.parsers;

import com.prt.recipefinder.models.Ingredient;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class RecipeTextAnalyzer {

    public static String readFile(String fileName) {

        try (InputStream input = RecipeTextAnalyzer.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("File not found: " + fileName);
            }

            return new String(input.readAllBytes(), StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + fileName, e);
        }
    }

    public static String extractTitle(String content){
        return content.lines().map(String::trim)
                .filter(line -> !line.isEmpty()).findFirst().orElse("");
    }

    public static List<Ingredient> extractIngredients(String content) {

        List<String> lines = content.lines()
                .filter(line -> !line.isBlank())
                .toList();

        return IngredientParser.parseIngredients(lines);
    }

    public static int extractPreparationTime(String content) {
        return RecipeParser.extractPreparationTime(content);
    }

    public static int extractTemperature(String content) {
        return RecipeParser.extractTemperature(content);
    }

    public static int extractServings(String content) {
        return RecipeParser.extractServings(content);
    }

    public static void analyzeRecipe(String content) {

        System.out.println("=== RECIPE ANALYSIS ===");

        System.out.println("\nRecipe name: "+extractTitle(content));

        System.out.println("\nIngredients:");

        List<Ingredient> ingredients = extractIngredients(content);

        for (Ingredient ingredient : ingredients) {
            System.out.println(
                    "- " + ingredient.getName() + ": " +
                            ingredient.getQuantity() + " " +
                            ingredient.getUnit()
            );
        }

        System.out.println("\nPreparation time: "
                + extractPreparationTime(content) + " minutes");

        System.out.println("Temperature: "
                + extractTemperature(content) + " °C");

        System.out.println("Servings: "
                + extractServings(content));
    }
}
