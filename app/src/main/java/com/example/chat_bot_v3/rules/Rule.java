package com.example.chat_bot_v3.rules;

import java.util.Random;
import java.util.regex.Pattern;

public class Rule {
    private final Pattern pattern;
    private final String[] responses;
    private final Random random;

    public Rule(String regex, String[] responses) {
        // Se Convierte sintaxis tipo AIML (*palabra*palabra*) a expresión regular válida
        // Reemplaza * por .* (cualquier texto), y agrega .* al inicio y final si no existen
        String regexAIML = regex
                .replace("*", ".*")      // Convierte comodines AIML
                .replaceAll("\\s+", " ") // Limpia espacios extra
                .trim();

        if (!regexAIML.startsWith(".*")) regexAIML = ".*" + regexAIML;
        if (!regexAIML.endsWith(".*")) regexAIML = regexAIML + ".*";

        this.pattern = Pattern.compile(regexAIML, Pattern.CASE_INSENSITIVE);
        this.responses = responses;
        this.random = new Random();
    }

    
    public Pattern getPattern() {
        return pattern;
    }

    public String[] getResponses() {
        return responses;
    }

    public String getRandomResponse() {
        if (responses == null || responses.length == 0) {
            return "Lo siento, aún no tengo información sobre eso 🤔";
        }
        return responses[random.nextInt(responses.length)];
    }
}
