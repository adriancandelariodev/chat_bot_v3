package com.example.chat_bot_v3.rules.carreras;

import com.example.chat_bot_v3.rules.Rule;

import java.util.ArrayList;
import java.util.List;

public class InformaticaRules {
    public static List<Rule> getRules() {
        List<Rule> rules = new ArrayList<>();

        rules.add(new Rule("*enfoque*informatica*", new String[]{
                "La Ingeniería Informática se enfoca en la administración de sistemas, redes y desarrollo de software empresarial.",
                "Su propósito es integrar soluciones tecnológicas en los procesos de las organizaciones.",
                "El enfoque principal está en la gestión de información y desarrollo de soluciones digitales."
        }));

        rules.add(new Rule("*materias*informatica*", new String[]{
                "Cursarás materias como bases de datos, programación, redes, gestión de proyectos y sistemas operativos.",
                "Las materias incluyen programación, redes, seguridad informática y administración de sistemas.",
                "Verás asignaturas relacionadas con software, hardware y redes."
        }));

        rules.add(new Rule("*duracion*informatica*", new String[]{
                "La carrera tiene una duración de 9 semestres.",
                "El programa académico dura aproximadamente 4 años y medio.",
                "Se cursa en 9 semestres, igual que las demás ingenierías."
        }));

        rules.add(new Rule("*trabaja*informatica*", new String[]{
                "Podrás trabajar en administración de sistemas, desarrollo de software o soporte técnico.",
                "El campo laboral incluye áreas de redes, desarrollo y mantenimiento de sistemas informáticos.",
                "Podrás desempeñarte como analista, programador o administrador de sistemas."
        }));

        return rules;
    }
}
