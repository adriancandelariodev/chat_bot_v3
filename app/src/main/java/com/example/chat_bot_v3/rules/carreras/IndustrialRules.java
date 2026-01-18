package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class IndustrialRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // EXISTENTES
        rules.add(new Rule("*enfoque*industrial*", new String[]{
                "La Ingeniería Industrial se enfoca en optimizar procesos productivos y administrativos.",
                "Su objetivo es mejorar la eficiencia y productividad en empresas e industrias.",
                "El enfoque principal está en la gestión de recursos y mejora continua."
        }));

        rules.add(new Rule("*materias*industrial*", new String[]{
                "Cursarás materias como administración, control de calidad, estadística, ergonomía y logística.",
                "Verás asignaturas sobre productividad, procesos industriales y gestión de proyectos.",
                "Las materias están orientadas a la eficiencia y mejora de sistemas productivos."
        }));

        rules.add(new Rule("*duracion*industrial*", new String[]{
                "La carrera dura 9 semestres, alrededor de 4 años y medio.",
                "El programa académico está diseñado para completarse en 9 semestres.",
                "Tiene una duración estándar de 9 semestres."
        }));

        rules.add(new Rule("*trabaja*industrial*", new String[]{
                "Podrás trabajar en áreas de control de calidad, procesos, producción o gestión administrativa.",
                "Los egresados trabajan en fábricas, empresas y consultorías industriales.",
                "El campo laboral incluye industrias, manufactura, calidad y gestión de operaciones."
        }));

        // -----------------------
        // NUEVAS REGLAS INTEGRADAS
        // -----------------------

        rules.add(new Rule("*industrial*trata*carrera*", new String[]{
                "Ingeniería Industrial optimiza procesos, mejora productividad y diseña sistemas eficientes.",
                "Es una carrera para quienes disfrutan resolver problemas, analizar datos y mejorar procesos."
        }));

        rules.add(new Rule("*industrial*estructura*", new String[]{
                "Son 260 créditos: 204 de materias básicas/pro., 31 especialidad, 10 residencia, 10 servicio social y 5 complementarias.",
                "La carrera suma 260 créditos en total entre materias, especialidad y prácticas."
        }));

        rules.add(new Rule("*industrial*materias*semestre*", new String[]{
                "1er semestre: Cálculo, ética, investigación, química, dibujo industrial (27 créditos).",
                "2do semestre: Electrónica, materiales, cálculo integral, sistemas, estadística, liderazgo (27 créditos).",
                "3er semestre: Metrología, álgebra lineal, cálculo vectorial, economía, estadística I, estudio del trabajo I (29 créditos).",
                "4to semestre: Fabricación, física, programación, IO I, estadística II, estudio del trabajo II, seguridad industrial (32 créditos).",
                "5to semestre: Proyectos, costos, operaciones, IO II, calidad, ergonomía, sustentabilidad (30 créditos).",
                "6to semestre: Investigación I, ingeniería económica, operaciones II, simulación, mantenimiento, mercadotecnia (30 créditos).",
                "7mo semestre: Investigación II, planeación financiera, instalaciones, manufactura, logística, calidad, máquinas industriales (31 créditos).",
                "8vo semestre: Proyectos, estrategia, CNC, CAD, industria 4.0 (29 créditos).",
                "9no semestre: Residencia profesional."
        }));

        rules.add(new Rule("*industrial*cadenas*", new String[]{
                "Cálculo → Integral → Vectorial → Física.",
                "Materiales → Procesos de fabricación.",
                "Probabilidad → Estadística I → Estadística II → Control de calidad.",
                "Álgebra lineal → Investigación de operaciones I.",
                "Estudio del trabajo I → II → IO II → Simulación / Ergonomía.",
                "Programación → IO II → Simulación.",
                "Máquinas industriales → CNC."
        }));

        rules.add(new Rule("*industrial*resumen*", new String[]{
                "Carrera de 9 semestres enfocada en optimizar sistemas de trabajo, mejorar procesos y elevar la productividad.",
                "Forma ingenieros capaces de mejorar procesos y sistemas industriales."
        }));

        return rules;
    }
}
