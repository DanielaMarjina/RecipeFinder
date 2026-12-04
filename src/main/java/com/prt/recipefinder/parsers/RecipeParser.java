package com.prt.recipefinder.parsers;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RecipeParser {

    private static final Pattern TIME_PATTERN = Pattern.compile(
            "(\\d+)\\s*(minute|min|ore|ora|hour|hours)"
    );

    private static final Pattern TEMPERATURE_PATTERN = Pattern.compile(
            "(\\d+)\\s*°?\\s*c"
    );

    private static final Pattern SERVINGS_PATTERN = Pattern.compile(
            "(\\d+)\\s*(portii|portie|servings|serving)"
    );

    public static int extractPreparationTime(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = TIME_PATTERN.matcher(normalizedText);

        int totalMinutes = 0;

        while (matcher.find()) {
            int value = Integer.parseInt(matcher.group(1));
            String unit = matcher.group(2);

            if (unit.equals("ora") || unit.equals("ore")
                    || unit.equals("hour") || unit.equals("hours")) {
                totalMinutes += value * 60;
            } else {
                totalMinutes += value;
            }
        }

        return totalMinutes;
    }

    public static int extractTemperature(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = TEMPERATURE_PATTERN.matcher(normalizedText);

        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }

        return 0;
    }

    public static int extractServings(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = SERVINGS_PATTERN.matcher(normalizedText);

        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }

        return 0;
    }
}
