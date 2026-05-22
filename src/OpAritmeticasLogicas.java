public class OpAritmeticasLogicas {

    public static void main(String[] args) {

        System.out.println("----------------------------------------------------------");
        System.out.println("------------- RELAÇÕES ARITMÉTICAS E LÓGICAS -------------");
        System.out.println("----------------------------------------------------------");
        System.out.println("");
        System.out.println("Valor de 'A' = 8");
        System.out.println("Valor de 'B' = 4");
        System.out.println("");
        mostrarOperadoresAritmeticos();
        System.out.println("");
        System.out.println("----------------------------------------------------------");
        System.out.println("");
        System.out.println("Valor de 'X' = 10");
        System.out.println("Valor de 'Y' = 20");
        System.out.println("");
        mostrarOperadoresRelacionais();
    }
    public static void mostrarOperadoresAritmeticos() {

        int a = 8;

        int b = 4;

        double soma = a + b;

        double subtracao = a - b;

        double multiplicacao = a * b;

        double divisao = a / b;

        double resto = a & b;

        System.out.println("Soma: " + soma);

        System.out.println("Subtração: " + subtracao);

        System.out.println("Multiplicação: " + multiplicacao);

        System.out.println("Divisão: " + divisao);

        System.out.println("Resto da divisão: " + resto);

    }

    public static void mostrarOperadoresRelacionais() {

        int x = 10;

        int y = 20;


        System.out.println("X é igual à Y? " + (x == y));

        System.out.println("X é diferente de Y? " + (x != y));

        System.out.println("X é maior que Y? " + (x > y));

        System.out.println("X é menor que Y? " + (x < y));

        System.out.println("X é maior ou igual à 15? " + (x >= 15));

        System.out.println("X é menor ou igual à 15? " + (x <= 15));

    }
}

