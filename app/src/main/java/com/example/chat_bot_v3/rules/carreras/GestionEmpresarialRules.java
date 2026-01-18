package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class GestionEmpresarialRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // EXISTENTES
        rules.add(new Rule("*enfoque*gestion*", new String[]{
                "La Ingeniería en Gestión Empresarial se enfoca en la administración, innovación y liderazgo organizacional.",
                "Su objetivo es desarrollar profesionales capaces de dirigir empresas con eficiencia y responsabilidad.",
                "El enfoque principal está en la gestión estratégica y desarrollo de negocios."
        }));

        rules.add(new Rule("*materias*gestion*", new String[]{
                "Cursarás materias como administración, contabilidad, mercadotecnia, recursos humanos y liderazgo.",
                "Verás asignaturas enfocadas en la gestión empresarial, finanzas y emprendimiento.",
                "Las materias están orientadas al desarrollo de habilidades gerenciales y liderazgo."
        }));

        rules.add(new Rule("*duracion*gestion*", new String[]{
                "La carrera tiene una duración de 9 semestres.",
                "El programa académico se completa en aproximadamente 4 años y medio.",
                "Son 9 semestres de formación integral en administración y negocios."
        }));

        rules.add(new Rule("*trabaja*gestion*", new String[]{
                "Podrás trabajar en administración, consultoría, recursos humanos o dirección empresarial.",
                "El campo laboral incluye empresas privadas, instituciones públicas y proyectos de emprendimiento.",
                "Los egresados se desempeñan en liderazgo organizacional y gestión de proyectos."
        }));

        // -----------------------
        // NUEVAS REGLAS INTEGRADAS
        // -----------------------

        rules.add(new Rule("*gestion*trata*carrera*", new String[]{
                "Gestionar empresas, tomar decisiones, liderar equipos y mejorar procesos.",
                "Aprenderás planeación estratégica, finanzas, mercadotecnia, recursos humanos y emprendimiento."
        }));

        rules.add(new Rule("*gestion*estructura*", new String[]{
                "La estructura es de 260 créditos: 205 de materias básicas/profesionales, 30 especialidad, 10 residencia, 10 servicio social y 5 complementarias.",
                "Son 260 créditos distribuidos entre materias, especialidad, servicio social y residencia."
        }));

        rules.add(new Rule("*gestion*materias*semestre*", new String[]{
                "1er semestre: Investigación, cálculo, desarrollo humano, gestión, física, química (27 créditos).",
                "2do semestre: Software empresarial, cálculo integral, contabilidad, dinámica social, ética, ley laboral (27 créditos).",
                "3er semestre: Marco legal, estadística, costos, habilidades directivas, economía, álgebra (28 créditos).",
                "4to semestre: Economía, estadística II, presupuestos, habilidades II, macroeconomía, investigación de operaciones (30 créditos).",
                "5to semestre: Tecnologías, estadística III, procesos, capital humano, investigación I, mercadotecnia (31 créditos).",
                "6to semestre: Seguridad, emprendimiento, producción I, diseño organizacional, investigación II, mercadotecnia (28 créditos).",
                "7mo semestre: Calidad, plan de negocios, producción II, gestión estratégica, sustentabilidad (29 créditos).",
                "8vo semestre: Cadena de suministros, mercadotecnia electrónica (5 créditos).",
                "9no semestre: Residencia profesional (10 créditos)."
        }));

        rules.add(new Rule("*gestion*resumen*", new String[]{
                "Carrera enfocada en administrar, dirigir y mejorar empresas mediante estrategias, procesos y liderazgo.",
                "Su enfoque es formar profesionales capaces de innovar y gestionar organizaciones."
        }));

        return rules;
    }
}
