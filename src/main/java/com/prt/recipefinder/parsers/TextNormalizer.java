package com.prt.recipefinder.parsers;

import java.text.Normalizer;
import java.util.Locale;

public class TextNormalizer {

    public static String normalize(String text) {
        if (text == null) {
            return "";
        }

        //System.out.println(text);

        String normalized = text.toLowerCase(Locale.ROOT);

        //System.out.println(normalized);

        normalized = normalized
                .replace('ș', 's')
                .replace('ț', 't')
                .replace('ş', 's')
                .replace('ţ', 't');

        //System.out.println(normalized);

        normalized = Normalizer.normalize(
                normalized,
                Normalizer.Form.NFD
        );

        //System.out.println(normalized);

        normalized = normalized.replaceAll("\\p{M}", "");

        //System.out.println(normalized);

        return normalized.trim().replaceAll("\\s+", " ");
    }
}
