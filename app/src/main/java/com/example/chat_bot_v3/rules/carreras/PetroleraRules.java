package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class PetroleraRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // EXISTENTES
        rules.add(new Rule("*enfoque*petrolera*", new String[]{
                "La Ingeniería Petrolera se enfoca en la exploración, perforación y producción de hidrocarburos.",
                "Su objetivo es formar ingenieros capaces de optimizar la extracción de petróleo y gas.",
                "El enfoque principal está en los procesos de perforación, producción y refinación."
        }));

        rules.add(new Rule("*materias*petrolera*", new String[]{
                "Verás materias como geología, perforación, producción, termodinámica y mecánica de fluidos.",
                "Las materias incluyen geología, física del petróleo, perforación y producción.",
                "Cursarás asignaturas orientadas a la ingeniería de yacimientos y producción petrolera."
        }));

        rules.add(new Rule("*duracion*petrolera*", new String[]{
                "La carrera dura 9 semestres.",
                "El plan de estudios está diseñado para completarse en aproximadamente 4 años y medio.",
                "Tiene una duración total de 9 semestres."
        }));

        rules.add(new Rule("*trabaja*petrolera*", new String[]{
                "Podrás trabajar en empresas del sector energético, petroleras o consultorías técnicas.",
                "Los egresados se desempeñan en exploración, producción y gestión de recursos energéticos.",
                "El campo laboral incluye compañías petroleras, investigación y perforación."
        }));

        // -----------------------
        // NUEVAS REGLAS INTEGRADAS
        // -----------------------

        rules.add(new Rule("*petrolera*trata*carrera*", new String[]{
                "Ingeniería Petrolera estudia la exploración, perforación, producción y manejo de hidrocarburos.",
                "Aprenderás geología, perforación de pozos, fluidos petroleros, yacimientos y seguridad industrial."
        }));

        rules.add(new Rule("*petrolera*estructura*", new String[]{
                "La carrera tiene 260 créditos: 202 materias básicas/profesionales, 33 de especialidad, 10 residencia, 10 servicio social y 5 complementarias.",
                "Son 260 créditos entre materias, especialidad y actividades formativas."
        }));

        rules.add(new Rule("*petrolera*materias*semestre*", new String[]{
                "1er semestre: Química, geología, cálculo, computación petrolera, ética, investigación (30 créditos).",
                "2do semestre: Química orgánica, geología de yacimientos, cálculo integral, álgebra lineal, estática, economía (30 créditos).",
                "3er semestre: Análisis numérico, geología de explotación, cálculo vectorial, dinámica, administración, termodinámica, sustentabilidad (33 créditos).",
                "4to semestre: Probabilidad petrolera, seguridad ambiental, ecuaciones, electricidad, fluidos, calidad petrolera (29 créditos).",
                "5to semestre: Métodos eléctricos, legislación petrolera, planos, fluidos petroleros, petrofísica, hidráulica (28 créditos).",
                "6to semestre: Flujo multifásico, bombeo, perforación, productividad, yacimientos, instrumentación, investigación I (32 créditos).",
                "7mo semestre: Conducción y manejo de hidrocarburos, terminación y mantenimiento de pozos, pozos no convencionales, fracturamiento, ingeniería de gas, yacimientos, investigación II (33 créditos).",
                "8vo semestre: Formulación de proyectos, recuperación mejorada, sistemas artificiales, riesgos, redes de recolección, servicio social."
        }));

        rules.add(new Rule("*petrolera*cadenas*", new String[]{
                "Química → Química Orgánica.",
                "Geología Petrolera → Geología de Yacimientos → Geología de Explotación.",
                "Cálculo → Integral → Vectorial → Ecuaciones Diferenciales.",
                "Termodinámica → Fluidos Petroleros → Flujo Multifásico → Conducción y Manejo.",
                "Hidráulica → Perforación → Terminación → Pozos No Convencionales.",
                "Bombeo → Conducción y Manejo → Evaluación de Proyectos.",
                "Productividad de pozos → Sistemas Artificiales.",
                "Producción de Gas → Redes de Colección."
        }));

        rules.add(new Rule("*petrolera*resumen*", new String[]{
                "Ingeniería Petrolera forma especialistas en extracción, perforación, análisis de yacimientos y manejo de hidrocarburos.",
                "Carrera de 9 semestres que combina geología, perforación, fluidos petroleros y producción."
        }));

        return rules;
    }
}
