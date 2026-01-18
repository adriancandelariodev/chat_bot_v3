package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class ContaduriaRules {

    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        // EXISTENTES
        rules.add(new Rule("*contador*trabajo*solo*declarar*impuesto*", new String[]{
                "No, un contador también analiza finanzas, elabora presupuestos y asesora a las empresas en temas económicos y fiscales.",
                "Además de impuestos, un contador gestiona recursos financieros y contables.",
                "Su labor incluye auditorías, control financiero y planeación económica."
        }));

        rules.add(new Rule("*contador*habilidades*necesito*buen*contador*", new String[]{
                "Se necesita responsabilidad, honestidad, análisis numérico y conocimientos en leyes fiscales.",
                "Debe tener pensamiento analítico, precisión y ética profesional.",
                "Es importante la organización, la lógica y el gusto por los números."
        }));

        rules.add(new Rule("*contador*duracion*programa*", new String[]{
                "La carrera dura 9 semestres (4 años y medio).",
                "El plan de estudios se cursa en 9 semestres.",
                "Su duración es de aproximadamente 4 años y medio."
        }));

        rules.add(new Rule("*contador*materias*importantes*carrera*", new String[]{
                "Cursarás materias como contabilidad, auditoría, costos, derecho fiscal, finanzas y administración.",
                "Entre las materias más destacadas están contabilidad financiera, auditoría y derecho fiscal.",
                "Estudiarás temas de costos, presupuestos, administración y finanzas corporativas."
        }));

        rules.add(new Rule("*contador*salida*laboral*buena*", new String[]{
                "Sí, es una carrera con amplia demanda en empresas, despachos contables e instituciones gubernamentales.",
                "Tiene excelente campo laboral tanto en el sector público como privado.",
                "Los contadores son indispensables en cualquier tipo de organización."
        }));

        rules.add(new Rule("*contador*trabajar*por*cuenta*", new String[]{
                "Sí, puedes trabajar de forma independiente brindando asesorías o llevando contabilidad de negocios.",
                "Puedes ofrecer tus servicios contables de manera particular.",
                "Muchos contadores trabajan de forma autónoma como consultores financieros."
        }));

        // -----------------------
        // NUEVAS REGLAS INTEGRADAS
        // -----------------------

        rules.add(new Rule("*contador*trata*carrera*", new String[]{
                "La carrera de Contador Público te enseña a llevar la contabilidad de una empresa, calcular impuestos y apoyar en decisiones financieras importantes.",
                "Formarte como contador significa aprender contabilidad, impuestos, auditoría y finanzas para apoyar a empresas en su crecimiento."
        }));

        rules.add(new Rule("*contador*estructura*carrera*", new String[]{
                "La carrera se compone de 260 créditos: 210 de materias básicas, 25 de especialidad, 10 de servicio social, 10 de residencia y 5 complementarias.",
                "Son 260 créditos distribuidos entre materias, especialidad, residencia, servicio social y complementarias."
        }));

        rules.add(new Rule("*contador*materias*semestre*", new String[]{
                "1er semestre: Introducción a la contabilidad, administración, álgebra lineal, derecho, desarrollo humano, investigación (27 créditos).",
                "2do semestre: Contabilidad II, ética, cálculo, derecho mercantil, estadística, comunicación (31 créditos).",
                "3er semestre: Contabilidad III, matemáticas financieras, derecho laboral, talento humano, informática (30 créditos).",
                "4to semestre: Sociedades, costos históricos, microeconomía, tributario, análisis financiero (30 créditos).",
                "5to semestre: Contabilidad avanzada, costos predeterminados, macroeconomía, fiscal procesal, auditoría (32 créditos).",
                "6to semestre: Contabilidad internacional, dirección, impuestos a PM, auditoría fiscal, informática II, planeación (33 créditos).",
                "7mo semestre: Impuestos PF, otros impuestos, proyectos, seguridad social, investigación II (33 créditos).",
                "8vo semestre: Seminario de impuestos, sistema fiscal, aduanas, economía social, finanzas (26 créditos).",
                "9no semestre: Residencia profesional."
        }));

        rules.add(new Rule("*contador*resumen*", new String[]{
                "La carrera dura 9 semestres, suma 260 créditos y combina contabilidad, impuestos, auditoría, leyes y finanzas.",
                "Contaduría forma profesionales en finanzas, impuestos y auditoría durante 9 semestres."
        }));

        return rules;
    }
}
