package com.prt.recipefinder;

import com.prt.recipefinder.parsers.IngredientNameParser;
import com.prt.recipefinder.parsers.IngredientParser;
import com.prt.recipefinder.parsers.TextNormalizer;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to RecipeFinder!");
        String text="Eu am 500 g de pui";
        //System.out.println(IngredientParser.extractQuantity(text));
        //System.out.println(TextNormalizer.normalize("Croșetă    (substantiv feminin) este un ac lung, cu vârful îndoit ca un cârlig."));
        //System.out.println(IngredientParser.extractUnit(text));
        System.out.println(IngredientNameParser.extractIngredientName(text));
    }
}