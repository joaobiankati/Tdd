package br.cesul.studentregistry.viewmodel;

import br.cesul.studentregistry.config.MongoConfig;
import br.cesul.studentregistry.model.Student;
import br.cesul.studentregistry.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

// Quais são os contrator (testes) que a vm deve cumprir
// 1 - loadAll -> Ligar o loading durante a operação e desligar no final. E preencher os itens com o que veio do repo
// 2 - addNew -> Validar os campos (se errados, nao salva), (se corretos, salvar no repo e atualizar a lista)
// 3 - toggleFlag -> Solicitar o banco alterar o active e atualizar a lista
// 4 - updateField -> Validar o range da nota, se valida atualiza no repo e atualiza na lista
public class StudentViewModelTest {
    private StudentRepository repo; // Fonte de dados
    private StudentListViewModel vm;

    @BeforeEach
    void setup(){
        repo = new StudentRepository(MongoConfig.database(), "students_vm_test");
        repo.deleteAll();
        vm = new StudentListViewModel(repo);
    }

    @Test
    @DisplayName("loadAll preenche itens e desliga loading no final")
    void loadALl_changesLoadingAndItems(){
        repo.save(new Student("Ana", "ana@bol.com", 7.5, true));
        repo.save(new Student("Joao", "joao@bol.com", 8.0, true));

        vm.loadAll();

        assertFalse(vm.loadingProperty().get(), "Loading deve ser falso no final");
        assertEquals(2, vm.getItems().size(), "Items deve conter exatamente 2 alunos");
    }
}
