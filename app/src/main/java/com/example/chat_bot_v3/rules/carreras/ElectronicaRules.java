package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class ElectronicaRules {

    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        rules.add(new Rule("*electronica*estudia*ingenier*electronica*", new String[]{
                "La Ingeniería Electrónica estudia el diseño, construcción y mantenimiento de sistemas electrónicos, de control y automatización.",
                "Se centra en circuitos, sensores, actuadores y sistemas digitales aplicados a la industria.",
                "Combina física, electrónica y programación para crear soluciones tecnológicas."
        }));

        rules.add(new Rule("*electronica*perfil*necesita*", new String[]{
                "Se requiere gusto por la tecnología, las matemáticas y la resolución de problemas técnicos.",
                "El perfil ideal incluye curiosidad por los aparatos electrónicos y la innovación tecnológica.",
                "Debe interesarte la electrónica, la lógica de circuitos y el diseño técnico."
        }));

        rules.add(new Rule("*electronica*duracion*programa*", new String[]{
                "Tiene una duración de 9 semestres, aproximadamente 4 años y medio.",
                "El programa académico está diseñado para cursarse en 9 semestres.",
                "La carrera se completa en alrededor de 4 años y medio."
        }));

        rules.add(new Rule("*electronica*areas*especializacion*principales*", new String[]{
                "Las áreas más comunes son automatización, robótica, telecomunicaciones y sistemas embebidos.",
                "También puedes especializarte en electrónica de potencia, instrumentación o diseño digital.",
                "Las principales ramas incluyen control industrial, comunicaciones y sistemas embebidos."
        }));

        rules.add(new Rule("*electronica*proyect*trabaja*ingenier*electronico*", new String[]{
                "Puede participar en proyectos de automatización industrial, control de procesos y sistemas de comunicación.",
                "Trabaja en diseño de circuitos, instrumentación y aplicaciones de telecomunicaciones.",
                "Colabora en proyectos de robótica, energías renovables y sistemas de control."
        }));

        rules.add(new Rule("*electronica*residenc*profesion*", new String[]{
                "Las residencias se realizan en industrias de manufactura, telecomunicaciones o empresas de automatización.",
                "Podrás realizar tus residencias en empresas de control industrial o centros de investigación.",
                "Durante las residencias aplicarás proyectos de diseño y mantenimiento electrónico."
        }));

        return rules;
    }
}
