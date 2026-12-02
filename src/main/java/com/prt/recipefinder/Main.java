package com.prt.recipefinder;

import com.prt.recipefinder.parser.IngredientParser;

public class Main {

    public static void main(String[] args) {
        System.out.println("Welcome to RecipeFinder!");
        System.out.println(IngredientParser.extractQuantity("Eu am 500 g de pui"));
    }
}