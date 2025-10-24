package br.cesul.studentregistry.repository;
import br.cesul.studentregistry.config.MongoConfig;
import br.cesul.studentregistry.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// 1 - O que o repositorio precisa oferecer para a viewmodel funcionar ?
//      - save(), deleteAll(), findAll(), updateField(), toggleFlag()

// 2 - Quais sao os comportamentos minimos que devem ser aprovados no teste
//      - ex: chamei Save e findAll >>> deve aumentar a lista
//      - toggleFlag deve alterar o booleano no doc
public class StudentRepositoyTest {
    // SUT - Subject Under Test: Repositorio concreto o qual faremos os testes
    private StudentRepository repo;

    @BeforeEach
    void setup(){
        // Conectar-se ao database 'studentregistry' (mongoconfig) e usar UMA coleção exclusiva de teste
        repo = new StudentRepository(MongoConfig.database(), "students_test");


        // Zera a coleção antes de cada caso
        // O @AfterEach é executado depois de cada teste, mesmo que haja algum erro no meio
        repo.deleteAll();
    }

    @Test
    @DisplayName("save + findall: a lista deve crescer")
    void saveAndFindAll_growList(){
        // Arrange
        Student s1 = new Student("Ana", "ana@x.com", 7.5, true);

        // Act
        repo.save(s1);
        List<Student> all = repo.findAll();

        // Assert
        assertEquals(1, all.size(), "Apos salvar um aluno, findAll deve retornar 1");
        assertEquals("Ana", all.get(0).getName(), "O nome do aluno deve ser Ana");
        //                              .get(0)
    }

    @Test
    @DisplayName("toggleFlag deve altenar campo 'active'")
    void toggleFlag_changesActive(){
        // Arrange
        Student s = new Student("Joao", "joao@x.com", 6.0, true);
        repo.save(s);
        String id = s.getId();

        // Sanitize Check: Garante que está 'ativo' ANTES de alternar (evitando falso positivo)
        assertTrue(repo.findAll().get(0).isActive(), "Pré-condição: deve iniciar como ativo");

        // Act
        repo.toggleFlag(id);

        // Assert
        assertFalse(repo.findAll().get(0).isActive(), "Após toggle, active deve ser falso");
    }
    @Test
    @DisplayName("toggleFlag deve altenar campo 'active'")
    void updateField_updatesGrade(){
        // Arrange
        Student s = new Student("Pedro", "pedro@x.com", 5.0, true);
        repo.save(s);
        String id = s.getId();

        // Act
        repo.updateField(id, 9.0);

        // Assert
        assertEquals(9.0, repo.findAll().get(0).getGrade(), 0.0001, "A nota deve ter sido atualizada para 9");
    }
}
