package com.prt.recipefinder.parsers;

import com.prt.recipefinder.models.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IngredientParser {

    private static final Pattern QUANTITY_PATTERN =
            Pattern.compile("\\d+(?:[.,]\\d+)?");

    private static final Pattern UNIT_PATTERN =
            Pattern.compile("\\b(kg|g|mg|ml|l|linguri|lingura|lingurita|lingurite)\\b");

    public static double extractQuantity(String text) {
        Matcher matcher = QUANTITY_PATTERN.matcher(text);

        if (matcher.find()) {
            return Double.parseDouble(
                    matcher.group().replace(',', '.')
            );
        }

        return 0;
    }

    public static String extractUnit(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = UNIT_PATTERN.matcher(normalizedText);

        if (matcher.find()) {
            return matcher.group();
        }

        return "";
    }

    public static Ingredient parseIngredient(String text) {
        String name = IngredientNameParser.extractIngredientName(text);
        double quantity = extractQuantity(text);
        String unit = extractUnit(text);

        return new Ingredient(name, quantity, unit);
    }

    public static List<Ingredient> parseIngredients(List<String> lines) {
        List<Ingredient> ingredients = new ArrayList<>();

        for (String line : lines) {
            Ingredient ingredient = parseIngredient(line);

            if (!ingredient.getName().isEmpty()) {
                ingredients.add(ingredient);
            }
        }

        return ingredients;
    }
}
