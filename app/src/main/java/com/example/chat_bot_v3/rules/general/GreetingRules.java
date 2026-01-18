package com.example.chat_bot_v3.rules.general;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class GreetingRules {

    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // Saludos
        rules.add(new Rule("*hola*|*holi*|*holaa*|*buenos dias*|*buenas tardes*|*buenas noches*|*que onda*", new String[]{
                "¡Hola! 😊 ¿Cómo estás hoy?",
                "¡Qué gusto saludarte! ¿En qué puedo ayudarte?",
                "¡Hola! Bienvenido al Tecnológico de Pánuco 💚"
        }));

        // Preguntar cómo está
        rules.add(new Rule("*como estas*|*como te va*|*que cuentas*|*que hay de nuevo*|*como andas*", new String[]{
                "Todo bien, gracias por preguntar 😊 ¿Y tú?",
                "¡Muy bien! Listo para ayudarte con información del Tec 💚",
                "Estoy excelente, siempre aprendiendo algo nuevo 😄"
        }));

        // Solicitar ayuda
        rules.add(new Rule("*ayuda*|*soporte*|*necesito ayuda*|*una pregunta*|*me ayudas*|*auxilio*|*orientame*", new String[]{
                "Claro, dime en qué puedo ayudarte 🤖",
                "Por supuesto, cuéntame tu duda 📘",
                "Estoy aquí para ayudarte, pregunta lo que necesites 💬"
        }));

        // Despedidas
        rules.add(new Rule("*adios*|*adiós*|*hasta luego*|*nos vemos*|*chau*|*chao*", new String[]{
                "¡Hasta pronto! 👋",
                "Fue un gusto ayudarte, nos vemos 😊",
                "Cuídate mucho y regresa cuando quieras 💚"
        }));

        // Agradecimientos
        rules.add(new Rule("*gracias*|*muchas gracias*|*te lo agradezco*", new String[]{
                "¡De nada! 😊",
                "Siempre es un placer ayudarte 💚",
                "Para eso estoy, ¡con gusto! 🤖"
        }));

        return rules;
    }
}
