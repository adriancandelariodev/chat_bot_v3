package com.example.chat_bot_v3.engine;

import com.example.chat_bot_v3.rules.DefaultResponses;
import com.example.chat_bot_v3.rules.Rule;
import com.example.chat_bot_v3.rules.carreras.*;
import com.example.chat_bot_v3.rules.general.GreetingRules;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

public class ResponseEngine {

    private final List<Rule> rules;

    public ResponseEngine() {
        rules = new ArrayList<>();

        // 🔹 Cargar todas las reglas definidas en tus clases
        rules.addAll(GreetingRules.getRules());
        rules.addAll(CarrerasRules.getRules());
        rules.addAll(SistemasRules.getRules());
        rules.addAll(InformaticaRules.getRules());
        rules.addAll(IndustrialRules.getRules());
        rules.addAll(PetroleraRules.getRules());
        rules.addAll(ElectronicaRules.getRules());
        rules.addAll(GestionEmpresarialRules.getRules());
        rules.addAll(ContaduriaRules.getRules());
        rules.addAll(AlimentariasRules.getRules());
    }

    /**
     * Procesa el mensaje del usuario, busca una coincidencia en las reglas
     * y devuelve una respuesta aleatoria adecuada.
     */
    public String getResponse(String userInput) {
        String normalized = normalize(userInput);

        for (Rule rule : rules) {
            Matcher matcher = rule.getPattern().matcher(normalized);
            if (matcher.find()) {
                return rule.getRandomResponse();
            }
        }

        //Si ninguna regla coincide, devuelve una respuesta aleatoria por defecto
        return DefaultResponses.getRandomResponse();
    }

    /**
     * Normaliza el texto eliminando acentos, mayúsculas y espacios extra
     * para mejorar las coincidencias de búsqueda.
     */
    private String normalize(String text) {
        if (text == null) return "";

        // Quitar acentos
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{M}", "");

        // Convertir a minúsculas y limpiar espacios
        normalized = normalized.toLowerCase().trim().replaceAll("\\s+", " ");
        return normalized;
    }
}
