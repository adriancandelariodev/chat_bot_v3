package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class AlimentariasRules {

    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // EXISTENTES
        rules.add(new Rule("*alimentarias*duracion*carrera*", new String[]{
                "La carrera dura 9 semestres, equivalentes a 4 años y medio.",
                "El programa académico se cursa en 9 semestres.",
                "Tiene una duración aproximada de 4 años y medio."
        }));

        rules.add(new Rule("*alimentarias*perfil*ingreso*recomienda*", new String[]{
                "Se recomienda tener interés en biología, química y el procesamiento de alimentos.",
                "El perfil de ingreso ideal incluye gusto por la ciencia y la seguridad alimentaria.",
                "Debe gustarte la investigación y el trabajo en laboratorios o plantas."
        }));

        rules.add(new Rule("*alimentarias*materias*principales*cursan*", new String[]{
                "Estudiarás microbiología, química de alimentos, conservación, biotecnología y control de calidad.",
                "Cursarás asignaturas como bioquímica, nutrición, microbiología y tecnología de alimentos.",
                "Aprenderás sobre análisis de alimentos, procesos industriales y control sanitario."
        }));

        rules.add(new Rule("*alimentarias*trabaja*egresado*", new String[]{
                "El egresado puede trabajar en industrias alimentarias, laboratorios de calidad o plantas procesadoras.",
                "Podrás trabajar en empresas de procesamiento de alimentos o en control sanitario.",
                "Los egresados también se desempeñan en investigación o innovación de productos alimenticios."
        }));

        rules.add(new Rule("*alimentarias*practicas*laboratorio*plantas*procesadoras*", new String[]{
                "Sí, se realizan prácticas en laboratorios de análisis, plantas procesadoras y áreas de desarrollo de productos.",
                "Durante la carrera harás prácticas en plantas de producción y control de calidad.",
                "Las prácticas permiten aplicar conocimientos de microbiología, análisis y conservación de alimentos."
        }));

        rules.add(new Rule("*alimentarias*residenc*productos*procesos*calidad*", new String[]{
                "Las residencias consisten en desarrollar proyectos de innovación, mejora de procesos o control de calidad alimentaria.",
                "Podrás realizar residencias en empresas de alimentos o laboratorios de control.",
                "Los proyectos de residencia suelen enfocarse en innovación y optimización de procesos productivos."
        }));

        // -----------------------
        // NUEVAS REGLAS INTEGRADAS
        // -----------------------

        rules.add(new Rule("*alimentarias*que*trata*carrera*", new String[]{
                "Industrias Alimentarias estudia cómo procesar, conservar y mejorar alimentos usando química, biología y tecnología.",
                "Aprenderás análisis de alimentos, microbiología, biotecnología y diseño de nuevos productos alimentarios."
        }));

        rules.add(new Rule("*alimentarias*estructura*carrera*", new String[]{
                "La carrera tiene 260 créditos: 210 de materias básicas y profesionales, 25 de especialidad, 10 de residencia, 10 de servicio social y 5 de actividades complementarias.",
                "Son 260 créditos en total entre materias, especialidad, residencia, servicio social y complementarias."
        }));

        rules.add(new Rule("*alimentarias*materias*semestre*", new String[]{
                "1er semestre: Biología, química inorgánica, cálculo, ética, investigación e introducción a IA (26 créditos).",
                "2do semestre: Química analítica, orgánica, cálculo integral, álgebra lineal, estadística, física (28 créditos).",
                "3er semestre: Bioquímica I, ecuaciones diferenciales, termodinámica, análisis de alimentos, diseño experimental, sustentabilidad (32 créditos).",
                "4to semestre: Bioquímica II, investigación, fluidos, microbiología, programación, control estadístico (29 créditos).",
                "5to semestre: Tecnología de frutas, carnes, cereales, calor y masa, evaluación sensorial (33 créditos).",
                "6to semestre: Calidad alimentaria, lácteos, innovación, envases, biotecnología, alimentos funcionales (26 créditos).",
                "7mo semestre: Operaciones mecánicas, diseño de plantas, toxicología, calidad en cárnicos y vegetales, patógenos (27 créditos).",
                "8vo semestre: Proyectos y diseño de cursos (9 créditos).",
                "9no semestre: Residencia profesional."
        }));

        rules.add(new Rule("*alimentarias*resumen*", new String[]{
                "La carrera forma especialistas en procesos, análisis y calidad de alimentos.",
                "Industrias Alimentarias combina ciencia, tecnología y procesos para mejorar productos alimentarios."
        }));

        return rules;
    }
}
