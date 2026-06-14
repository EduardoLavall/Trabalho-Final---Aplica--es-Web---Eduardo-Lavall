package br.edu.ufn.trabalhofinal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TrabalhoController {

    @GetMapping("/aluno")
    public String aluno() {
        return "Nome: Joao da Silva\nCurso: Sistemas de Informacao";
    }

    @GetMapping("/professor")
    public String professor() {
        return "Professor: Ana Paula Canal\nDisciplina: Sistemas Operacionais";
    }

    @GetMapping("/calculadora")
    public String calculadora(@RequestParam double a,
                              @RequestParam double b,
                              @RequestParam String operacao) {

        double resultado;

        switch (operacao.toLowerCase()) {
            case "soma":
                resultado = a + b;
                break;
            case "subtracao":
                resultado = a - b;
                break;
            case "multiplicacao":
                resultado = a * b;
                break;
            case "divisao":
                if (b == 0) {
                    return "Nao e possivel dividir por zero!";
                }
                resultado = a / b;
                break;
            default:
                return "Operacao invalida!";
        }

        if (resultado == (long) resultado) {
            return "Resultado: " + (long) resultado;
        }

        return "Resultado: " + resultado;
    }
}
