package com.prt.recipefinder;

import com.prt.recipefinder.parsers.IngredientNameParser;
import com.prt.recipefinder.parsers.IngredientParser;
import com.prt.recipefinder.parsers.RecipeParser;
import com.prt.recipefinder.parsers.TextNormalizer;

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
        System.out.println(IngredientNameParser.extractIngredientNames(text));
    }
}