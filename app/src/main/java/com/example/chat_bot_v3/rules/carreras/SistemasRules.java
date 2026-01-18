package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class SistemasRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        rules.add(new Rule("*enfoque*sistemas*", new String[]{
                "La Ingeniería en Sistemas Computacionales se enfoca en el desarrollo de software, redes e inteligencia artificial.",
                "Su objetivo es formar profesionales capaces de diseñar, implementar y mantener sistemas informáticos.",
                "El enfoque principal está en la creación de soluciones tecnológicas innovadoras."
        }));

        rules.add(new Rule("*materias*sistemas*", new String[]{
                "Cursarás materias como programación, bases de datos, redes, inteligencia artificial y desarrollo web.",
                "Las materias incluyen programación, IA, redes, bases de datos y sistemas operativos.",
                "Verás asignaturas de desarrollo de software, bases de datos y proyectos tecnológicos."
        }));

        rules.add(new Rule("*duracion*sistemas*", new String[]{
                "La carrera dura 9 semestres, es decir, unos 4 años y medio.",
                "El programa está diseñado para completarse en 9 semestres.",
                "Son 9 semestres de formación profesional."
        }));

        rules.add(new Rule("*residenc*sistemas*", new String[]{
                "Las residencias se realizan en empresas tecnológicas, instituciones educativas o áreas de TI aplicando proyectos reales.",
                "Podrás hacer residencias en empresas de software o telecomunicaciones.",
                "Las residencias te permiten aplicar tus conocimientos en proyectos tecnológicos reales."
        }));

        rules.add(new Rule("*trabaja*sistemas*", new String[]{
                "Podrás trabajar en desarrollo de software, redes, ciberseguridad o soporte técnico.",
                "Los egresados trabajan en áreas como programación, soporte técnico y desarrollo web.",
                "Tendrás campo laboral en desarrollo de sistemas, redes y gestión de proyectos tecnológicos."
        }));

        return rules;
    }
}
