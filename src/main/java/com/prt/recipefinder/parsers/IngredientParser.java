package com.prt.recipefinder.parsers;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IngredientParser {

    private static final Pattern QUANTITY_PATTERN =
            Pattern.compile("\\d+(?:[.,]\\d+)?");

    public static double extractQuantity(String text) {
        Matcher matcher = QUANTITY_PATTERN.matcher(text);

        if (matcher.find()) {
            return Double.parseDouble(
                    matcher.group().replace(',', '.')
            );
        }

        return 0;
    }
}
