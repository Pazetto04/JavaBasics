public class ExemplosIf {

    public static void mediaNotas(){
        double nota = 8.5;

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
    public static void usuarioIdade(){

        int idade = 20;


        if (idade >= 18){
            System.out.println("O usuário é maior de idade (idade fornecida: " + idade + ")");
        } else {
            System.out.println("O usuário é menor de idade (idade fornecida:  " + idade + ")");
        }

    }
    public static void main(String[] args) {
        System.out.println("-------------------------");
        System.out.println("------- Uso de if -------");
        System.out.println("-------------------------");
        System.out.println();
        System.out.println("Verificação de idade");
        System.out.println();
        usuarioIdade();
        System.out.println();
        System.out.println("Verificação de nota");
        mediaNotas();
    }
}
