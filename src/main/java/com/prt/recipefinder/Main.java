package com.prt.recipefinder;

import com.prt.recipefinder.parsers.IngredientParser;
import com.prt.recipefinder.parsers.TextNormalizer;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to RecipeFinder!");
        System.out.println(IngredientParser.extractQuantity("Eu am 500 g de pui"));
        System.out.println(TextNormalizer.normalize("Croșetă          (substantiv feminin) este un ac lung, cu vârful îndoit ca un cârlig, folosit la împletit dantele sau tricoturi din ață ori lână, sau la mașinile de tricotat."));
    }
}