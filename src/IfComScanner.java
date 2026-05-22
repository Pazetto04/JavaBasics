import java.util.Scanner;

public class IfComScanner {

    public static void entradaCinema(){ //Uso de if com || (ou)

        Scanner input = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int age = input.nextInt();

        input.nextLine();

        System.out.println("Digite se é estudante: (sim ou não)");
        String student = input.nextLine();

        if (age < 18 || student.equalsIgnoreCase("sim")){

            System.out.println("Você tem direito à meia entrada");

        } else {
            System.out.println("Você não é apto para meia entrada");
        }

        input.close();


    }

    public static void idadeComNacionalidade(){ //If com uso de &&

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = entrada.nextInt(); //Relaciona idade com o valor no objeto 'entrada'

        //Prepara o objeto 'entrada' para receber uma nova entrada (clear buffer)
        entrada.nextLine();

        System.out.println("Confirme se é brasileiro natural/naturalizado ('sim' ou 'não')");
        String nacionalidade = entrada.nextLine().toLowerCase(); //Relaciona nacionalidade com o valor no objeto 'entrada'
        
        if (idade < 16 && nacionalidade.equals("sim")){
            System.out.println("Você não pode votar pois tem " + idade + " anos.");
        } else if (idade >= 16 && nacionalidade.equals("sim")) {

            System.out.println("Você está apto para votar");

        } else {
            System.out.println("Você não é apto para votar pois não é brasileiro");
        }
        entrada.close();

    }
    public static void lerNotaAluno(){ //Uso de If e Else

        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a sua nota: ");
        double nota = entrada.nextDouble();

        if (nota >= 7) {

            System.out.println("Aluno aprovado");
            System.out.println("Nota: " + nota);

        } else if (nota >= 5 ) {

            System.out.println("Aluno em recuperação");
            System.out.println("Nota: " + nota);
        } else {

            System.out.println("Aluno reprovado");
            System.out.println("Nota: " + nota);

        }

    }
    public static void main(String[] args) {

        entradaCinema();

    }
}
