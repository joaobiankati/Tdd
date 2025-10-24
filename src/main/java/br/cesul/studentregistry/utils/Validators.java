package br.cesul.studentregistry.utils;


public class Validators {
    // Para que o teste notBlank passe precisamos implementar o minimo ou seja (dada uma entrada, checar null e espaços)

    // Construtor privado: Esta classe nao deve ser instanciada (apenas uso estatico)
    private Validators() {
    }

    public static boolean notBlanck(String input){
        // 1 - Checar null
        // 2 - Retirar espaços e ver se esta vazio
        return input != null && !input.trim().isEmpty();
    }

    public static boolean email(String input){
        // O que espera o teste?
        // - Não pode ser nulo
        // - Precisa ter @
        // - Tem que ter "." depois do @
        // - O "." não é o ultimo caractere

        if(!notBlanck(input)) return false;

        // Encontrar posições de @ e do ULTIMO ponto
        // Retorna a posição de @ ou -1 se não houver

        // inRange -> true quando se "valor" pertencer ao intervalo [min,max]
        int arroba = input.indexOf("@");
        int ponto = input.lastIndexOf('.');

        return arroba > 0 && ponto > arroba + 1 && ponto < input.length() - 1;
    }
    public static boolean inRange(double valor, double min, double max){
        return valor >= min && valor <= max;
    }
}