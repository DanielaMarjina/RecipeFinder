package com.prt.recipefinder.parsers;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IngredientNameParser {
    private static final List<String> INGREDIENTS = List.of(
            "piept de pui",
            "pulpe de pui",
            "carne de pui",
            "carne de porc",
            "carne de vita",
            "carne tocata",
            "piept de curcan",
            "pui",
            "porc",
            "vita",
            "curcan",
            "somon",
            "ton",
            "sunca",
            "bacon",

            "lapte",
            "lapte de cocos",
            "smantana",
            "smantana pentru gatit",
            "unt",
            "branza",
            "branza feta",
            "parmezan",
            "mozzarella",
            "cascaval",
            "iaurt",
            "iaurt grecesc",
            "oua",

            "cartofi",
            "morcovi",
            "ceapa",
            "ceapa verde",
            "usturoi",
            "rosii",
            "rosii cherry",
            "ardei",
            "ardei gras",
            "ardei iute",
            "castraveti",
            "dovlecei",
            "vinete",
            "ciuperci",
            "spanac",
            "broccoli",
            "conopida",
            "varza",
            "salata verde",
            "porumb",
            "mazare",
            "fasole",
            "masline",
            "lamaie",
            "linte",

            "mere",
            "banane",
            "lamai",
            "portocale",
            "capsuni",
            "afine",
            "avocado",

            "faina",
            "orez",
            "paste",
            "spaghete",
            "macaroane",
            "fulgi de ovaz",
            "malai",
            "pesmet",
            "paine",

            "sare",
            "piper",
            "boia dulce",
            "boia iute",
            "oregano",
            "busuioc",
            "cimbru",
            "rozmarin",
            "patrunjel",
            "marar",
            "scortisoara",
            "nucsoara",
            "zahar",
            "zahar vanilat",
            "miere",
            "ulei",
            "ulei de masline",
            "otet",
            "mustar",
            "sos de soia",
            "pasta de tomate",
            "bulion",
            "suc de lamaie",

            "nuci",
            "migdale",
            "alune",
            "seminte de susan",
            "seminte de chia",
            "seminte de floarea soarelui"
    );

    private static final Pattern INGREDIENT_PATTERN = Pattern.compile(
            "\\b(" +
                    INGREDIENTS.stream()
                            .sorted((a, b) -> b.length() - a.length())
                            .map(Pattern::quote)
                            .collect(java.util.stream.Collectors.joining("|")) +
                    ")\\b"
    );

    public static String extractIngredientName(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = INGREDIENT_PATTERN.matcher(normalizedText);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return "";
    }

    public static List<String> extractIngredientNames(String text) {
        String normalizedText = TextNormalizer.normalize(text);
        Matcher matcher = INGREDIENT_PATTERN.matcher(normalizedText);

        List<String> ingredients = new ArrayList<>();

        while (matcher.find()) {
            ingredients.add(matcher.group(1));
        }

        return ingredients;
    }
}
