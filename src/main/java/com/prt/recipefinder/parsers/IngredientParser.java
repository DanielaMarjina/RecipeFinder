package com.prt.recipefinder.parsers;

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
}
