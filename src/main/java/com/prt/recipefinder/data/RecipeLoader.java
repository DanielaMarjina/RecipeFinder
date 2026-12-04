package com.prt.recipefinder.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prt.recipefinder.models.Recipe;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class RecipeLoader {

    public static List<Recipe> loadRecipes() {
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream input = RecipeLoader.class
                .getClassLoader()
                .getResourceAsStream("recipes.json")) {

            if (input == null) {
                throw new RuntimeException("recipes.json not found!");
            }

            return mapper.readValue(
                    input,
                    new TypeReference<List<Recipe>>() {}
            );

        } catch (IOException e) {
            throw new RuntimeException("Error loading recipes!", e);
        }
    }
}