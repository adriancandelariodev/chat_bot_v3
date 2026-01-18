package com.example.chat_bot_v3.rules;

import java.util.Random;

public class DefaultResponses {

    private static final String[] defaultResponses = {
            "No entendí bien tu pregunta, ¿podrías reformularla?",
            "Puedo ayudarte con información sobre las carreras del Tecnológico, ¿qué te gustaría saber?",
            "Lo siento, no tengo información exacta sobre eso. ¿Podrías preguntarlo de otra forma?",
            "Si tu duda es muy específica, puedes comunicarte directamente con el área académica del ITSP.",
            "No encontré una respuesta para eso, pero puedo contarte sobre las ingenierías que ofrece el Tecnológico.",
            "Podrías intentar preguntarlo de otro modo o mencionar la carrera que te interesa.",
            "No tengo datos sobre eso, pero puedo orientarte sobre las carreras disponibles en el ITSP.",
            "¿Podrías darme más detalles? Así podré ofrecerte una respuesta más precisa.",
            "Recuerda que puedo darte información sobre materias, duración o perfil de ingreso de cada carrera."
    };

    public static String getRandomResponse() {
        Random random = new Random();
        return defaultResponses[random.nextInt(defaultResponses.length)];
    }
}
