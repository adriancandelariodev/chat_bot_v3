package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class CarrerasRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // Carreras generales del ITSP
        rules.add(new Rule("*carreras*ofrece*", new String[]{
                "El ITSP ofrece las siguientes ingenierías: Sistemas, Informática, Industrial, Petrolera, Electrónica, Mecatrónica, Gestión Empresarial y la carrera de Contaduría.",
                "Las opciones académicas en el ITSP son: Ingeniería en Sistemas, Informática, Industrial, Petrolera, Electrónica, Mecatrónica, Gestión Empresarial y Contaduría.",
                "Puedes estudiar en el Tecnológico: Sistemas, Informática, Industrial, Petrolera, Electrónica, Mecatrónica, Gestión Empresarial o Contaduría."
        }));

        return rules;
    }
}
