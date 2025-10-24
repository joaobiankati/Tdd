package br.cesul.studentregistry.model;

// Aqui fica todos os testes do StudentModel
//      O passo a passo é o seguinte
// 1 - Pense primeiro no contrato que é (o que a entidade deve garantir), ao criar um novo estudante, o student tem um id gerado, strings vaizas, nota 0.0, ativa =true
//      O topico 1 é o contrato de sua entidade/para esta classe
// 2 - Depois escrever o primeiro teste o "Red" Red-Green-Refactor, expressar esse contrato que foi escrito no teste "defaultConstructor_initializesFields"
// 3 - Fazer o minimo (opcional) para passar o "Green", implementando o construtor com getters e setters inicializando os atributos
// 4 - Refactor = Refatorar (sem mudar comportamento)  = Melhorar o codigo deixando-o mais profundo porem mantendo os testes passando
// Tendo que repetir tudo isso para quantos testes forem necessarios

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {
    @Test
    @DisplayName("Construtor padrão inicia id, strings vazias, nota 0.0, ativo = true")
    void defaultConstructor_initializesFields() {
        // Na fase do Arrange é onde preparamos as variaveis para serem executadas
        // Act - Ação UNICA, uma ação por teste e clara: Criar o Student pelo constructor padrão
        Student s = new Student();


        // Assert - Assegurar se deu certo ou não = Validar cada parte do contrato inicial
        assertNotNull(s.getId(), "ID deve ser gerado, nunca nulo");
        assertEquals("", s.getName(), "Nome inicia como String Vazia");
        assertEquals("", s.getEmail(), "Email inicia como String Vazia");
        assertEquals(0.0, s.getGrade(), 0.0001, "Nota inicia como 0.0");
        assertTrue(s.isActive(), "Aluno ativo");
    }

    @Test
    @DisplayName("Construtor completo preenche todos os campos (excesso o id)")
    void fullConstructor_setFields(){
        // Arrange
        String name = "Fagas";
        String email = "fagas@bol.com";
        double grade = 8.5;
        boolean active = false;

        // Act
        Student s = new Student(name, email, grade, active); // Passamos attrs a instancia e no construtor

        // Assert
        assertNotNull(s.getId(), "Id deve ser gerado no construtor");
        assertEquals(name, s.getName(), "Nome deve refletir o (name)");
        assertEquals(email, s.getEmail(), "Email deve refletir o (email)");
        assertEquals(grade, s.getGrade(), 0.0001, "Grade deve refletir o (grade)");
        assertFalse(s.isActive(), "Active deve refletir o (active)");
    }
}
