package br.cesul.studentregistry.utils;

// Testar se as validações de UI funcionam corretamente
// 1 - O que a viewModel vai precisar decidir?
//      - Texto não pode ser vazio -> Not Blank
//      - Email tem que ter um formato plausivel
//      - A nota tem que estar entre 0 e 10

// Ao inves de reescrever 10 vezes o mesmo teste com valores diferentes
// Vamos usar o Teste Parametrizado, é um teste que roda varias vezes, uma para cada conjunto (entrada - saida)
// Esse teste recebe "Parametros" que vem de alguma fonte de dados
// Constuma-se utilizar a @CsvSource
// Cada linha do csv armazena valores de teste, separa por virgula e o ultimo deles representa se este conjunto de dados deve passar ou não

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorsTest {
    // Garantir que nenhum dos dados sejam nulo ou vazio
    // notBlanck(String) -> só é true se NÃO for null e tem algo além de espaços

    @ParameterizedTest // Teste executado varias vezes (uma por linha do csv)
    @DisplayName("notBlanck deve detectar string validas/invalidas")
    @CsvSource(
            value = {
                    // Formato de cada linha: "Entrada, resultadoEsperado"
                    // Casos validos (esperado = true)
                    "'abc', true", // Texto normal
                    "' x', true", // Tem espaço porem tem conteudo
                    // Casos invalidos (esperado = false)
                    "'    ', false",
                    "'', false",
                    "null, false",
            },
            nullValues = {"null"}
    )

    void notBlanck_tests(String input, boolean expected){
        // Arrange nao tera, pois os dados ja sao disponibilizados nos parametros, nao precisando "arranjar" os valores
        // Act

        boolean resultado = Validators.notBlanck(input);

        // Assert

        assertEquals(expected, resultado, "Notblanck errado");

        // COMO PROGRAMADOR eu pensei no seguinte:
        // 1 - Listei os casos que me interessas (Validos, Invalidos, Bordas)
        // 2 - Transformei os dados em linhas csv
        // 3 - Escrevi um unico teste que compara um dado input com um dado expected
        //
    }

    // Validação de email faremos simples, regras:
    // - Tem que ter @
    // - Tem que ter "." depois do @
    // - E o "." não é o ultimo caractere
    @ParameterizedTest
    @DisplayName("Email simples deve validar formato basico")
    @CsvSource(
            value = {
                    // Validos
                    "fagas@exemplo.com, true",
                    "tadala@bol.com, true",
                    // Invalidos
                    "sem-arroba.com, false",
                    "arroba@semponto, false",
                    "@vazio.com, false",
                    "null, false"
            },
            nullValues = {"null"}
    )


    void email_tests(String input, boolean expected){
        // Act
        boolean resultado = Validators.email(input);

        // Assert
        assertEquals(expected, resultado, "Email errado");
    }

    // inRange: true se min (0) <= valor <= max (10)
    // Checar se tal coisa esta entre 0 a 10
    @ParameterizedTest
    @DisplayName("inRange deve checar intervalo 0..10")
    @CsvSource({
            "0, true", // Limite inferior incluso o menor numero possivel tem que ser true (0)
            "10, true", // Limite superior incluso
            "5, true", // Validar o valor do meio
            "-1, false",
            "10.1, false"
    })

    void inRange_tests(double valor, boolean expected){
        boolean result = Validators.inRange(valor, 0, 10);

        assertEquals(expected, result, "inRange incorreto");
    }
}
