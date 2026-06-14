package br.edu.ufn.trabalhofinal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TrabalhoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarAluno() throws Exception {
        mockMvc.perform(get("/aluno"))
                .andExpect(status().isOk())
                .andExpect(content().string("Nome: Joao da Silva\nCurso: Sistemas de Informacao"));
    }

    @Test
    void deveRetornarProfessor() throws Exception {
        mockMvc.perform(get("/professor"))
                .andExpect(status().isOk())
                .andExpect(content().string("Professor: Ana Paula Canal\nDisciplina: Sistemas Operacionais"));
    }

    @Test
    void deveRealizarSoma() throws Exception {
        mockMvc.perform(get("/calculadora")
                        .param("a", "10")
                        .param("b", "5")
                        .param("operacao", "soma"))
                .andExpect(status().isOk())
                .andExpect(content().string("Resultado: 15"));
    }

    @Test
    void deveRetornarOperacaoInvalida() throws Exception {
        mockMvc.perform(get("/calculadora")
                        .param("a", "10")
                        .param("b", "5")
                        .param("operacao", "teste"))
                .andExpect(status().isOk())
                .andExpect(content().string("Operacao invalida!"));
    }
}
