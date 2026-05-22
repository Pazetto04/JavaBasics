import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Scanner;

public class Listas {

    public static void Example01(){
        ArrayList<String> names = new ArrayList<>();

        names.add("John");

        names.add("Luke");

        names.add("Matthew");

        names.add("Mark");

        System.out.println("Lista completa, na ordem de adição de nomes: ");

        System.out.println(names);

        System.out.println("Lista ordenada por números: ");

        for (int x = 0; x < names.size(); x++){
            System.out.println((x + 1) + " nome: " + names.get(x)); //names.get(x) referencia à posição do nome no array (posição 0, 1, 2 ...)
        }

        System.out.println("Quantidade de nomes na lista: " + names.size());
    }

    public static void Example02(){
        System.out.println("==== Lista de notas de um aluno ====");

        ArrayList<Integer> studentGrades = new ArrayList<>(Arrays.asList(8, 9, 7, 10));

        System.out.println("Notas do Aluno: " + studentGrades); //Imprime notas do aluno

        System.out.println("==================");

        String message = "Bom dia";

        System.out.println("Mensagem: " + message);

        System.out.println("Tipo: String");

        ArrayList<String> stringsList = new ArrayList<>(Arrays.asList("Hello", "World")); //Array de Strings

        System.out.println("Lista de Strings: " + stringsList);

        System.out.println("=============");

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3)); //Array de tipos INT
        System.out.println("Lista antes da alteração: " + list);
        System.out.println("------------------");
        list.set(0,100); //Altera o item da posição 0 (No caso o número 1 do array) para 100
        list.set(1,50); //Altera o item da posição 1 (No caso o número 2 do array) para 50
        System.out.println("Lista Alterada: " + list);
    }

    public static void Example03(){
        System.out.println("== Criando e acessando listas em Java ==");

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        System.out.println("Lista de números: " + numbers);

        ArrayList<String> names = new ArrayList<>(Arrays.asList("John, Matthew, Simon, Luke"));

        System.out.println("Lista com Nomes: " + names);

        ArrayList<Object> mixed = new ArrayList<>(); //Object possibilita diferentes tipos de variáveis em uma
                                                    //lista, mas não é uma prática recomendada.
        mixed.add(10); //Inteiro
        mixed.add("Wick"); //String
        mixed.add(2.5); //Valor decimal
        mixed.add(new ArrayList<>(Arrays.asList("A", "B"))); //Array
        mixed.add(true); //Booleano

        System.out.println("Lista mista: " + mixed);
    }

    public static void Example04(){
        System.out.println("==== 1. Adicionar Elementos ====");

        ArrayList<String> names = new ArrayList<>(Arrays.asList("Luke", "John"));
        System.out.println("Lista original: " + names);
        names.add("Matthew"); //Adição do nome Matthew na última posição
        System.out.println("Lista com a adição simples: " + names);
        names.add(1,"Paul");//Adicionando o nome Paul na posição específica 1
        System.out.println("Lista com a adição usando index (Em uma posição específica): " + names);
        System.out.println("============================================");
        System.out.println("======= 2. Removendo Elementos =======");
        System.out.println("Lista sem exclusão: " + names);
        names.remove("Paul"); //Remove o nome "Paul"
        System.out.println("Lista com elemento removido: " + names);
        names.add(1,"Paul"); //Restaurando nome removido
        System.out.println("======= Removendo uma posição específica =======");
        System.out.println("Lista sem exclusão: " + names);
        names.remove(2); //Remove o nome na posição 2, sem necessidade de descrevê-lo
        System.out.println("Lista com elemento removido: " + names);
        names.add(2,"Paul"); //Restaurando o nome removido
        System.out.println("======= Removendo o último nome =======");
        System.out.println("Lista sem exclusão: " + names);
        names.remove(names.size() - 1);
        System.out.println("Lista com elemento removido: " + names);
        names.add("Matthew"); //Restaurando o nome removido
        System.out.println("============================================");
        System.out.println("======= 3. Concatenar Listas =======");

        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3));
        System.out.println("Lista 1: " + list1);
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(4, 5, 6));
        System.out.println("Lista 2: " + list2);
        ArrayList<Integer> combination = new ArrayList<>(list1);
        combination.addAll(list2); //Adiciona a lista 2 no final da lista 1
        System.out.println("Concatenação da Lista 1 e Lista 2: " + combination);
        System.out.println("======= Concatenando a Lista 2 na Lista 1 =======");
        System.out.println("Lista 1: " + list1);
        System.out.println("Lista 2: " + list2);
        list1.addAll(list2); //Adiciona a Lista 2 DIRETAMENTE na Lista 1
        System.out.println("Lista 1 + Lista 2: " + list1);
        System.out.println("============================================");
        System.out.println("======= 4. Repetir Listas =======");

        ArrayList<String> repeat = new ArrayList<>();//Cria uma lista sem tamanho definido

        for (int x = 0; x < 3; x++){ //Cria um loop de X que enquanto x < 3, executará o bloco
            repeat.add("A"); //Adiciona "A" na lista
            repeat.add("B"); //Adiciona "B" na lista
        }
        System.out.println("Repetição Manual da lista" + repeat);

        System.out.println("============================================");
        System.out.println("======= 5. Verificando se um item está na lista =======");
        ArrayList<String> starWarsTroops = new ArrayList<>();
        starWarsTroops.add("Stormtrooper".toLowerCase());
        starWarsTroops.add("Rebels".toLowerCase());
        starWarsTroops.add("Jedis".toLowerCase());
        starWarsTroops.add("Siths".toLowerCase());
        System.out.println("Lista: " + starWarsTroops);
        System.out.println("Contém Stormtrooper? " + starWarsTroops.contains("Stormtrooper".toLowerCase()));
        System.out.println("Contém Jedi? " + starWarsTroops.contains("Jedis".toLowerCase()));
        System.out.println("Contém Mandalorianos? " + starWarsTroops.contains("Mandalorians".toLowerCase()));
    }

    public static void Example05(){
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(23, 80, 45, 19, 75, 141));

        System.out.println("==== Lista Original de Números ====");
        System.out.println(numbers);
        Collections.sort(numbers); //Ordenando Números em ordem Crescente
        System.out.println("==== Lista Crescente dos Números ====");
        System.out.println(numbers);
        System.out.println("==== Lista Decrescente dos Números ====");
        Collections.sort(numbers, Collections.reverseOrder()); //Organizando de forma decrescente
        System.out.println(numbers);
        System.out.println("==== Invertendo a ordem da lista ====");
        Collections.reverse(numbers); //Aqui, invertemos a ordem da lista. Como ela estava organizada de forma DESCRESCENTE, se tornou crescente novamente
        System.out.println(numbers);
        int found80 = 0;
        System.out.println("==== Lista Números ====");
        System.out.println(numbers);
        for(int number : numbers){
            if(number == 80){
                found80++;
            }
        }
        System.out.println("==== Buscando Index ====");
        int index75 = numbers.indexOf(75);
        if (index75 != -1){
            System.out.println("Indíce do número 75: " + index75);
        } else {
            System.out.println("Número 23 não existe na lista");
        }

        System.out.println("Número de vezes que 80 aparece na string: " + found80);
        ArrayList<String> starWarsTroops = new ArrayList<>();
        starWarsTroops.add("Stormtrooper".toLowerCase());
        starWarsTroops.add("Rebels".toLowerCase());
        starWarsTroops.add("Jedis".toLowerCase());
        starWarsTroops.add("Stormtrooper".toLowerCase());
        starWarsTroops.add("Siths".toLowerCase());
        starWarsTroops.add("Rebels".toLowerCase());
        starWarsTroops.add("Stormtrooper".toLowerCase());
        starWarsTroops.add("Rebels".toLowerCase());
        starWarsTroops.add("Siths".toLowerCase());
        starWarsTroops.add("Stormtrooper".toLowerCase());

        int foundStormtrooper = 0;
        System.out.println("==== Lista de Strings ====");
        System.out.println(starWarsTroops);
        System.out.println("Contagem de Stormtroopers:");
        for (String troopers : starWarsTroops){
            if (troopers.equals("Stormtrooper".toLowerCase())){
                foundStormtrooper++;
            }
        }
        System.out.println("Stormtroopers repetidos na lista: " + foundStormtrooper);

        System.out.println("==== Buscando Index ====");
        int indexStormtrooper = starWarsTroops.indexOf("Stormtrooper".toLowerCase());
        if (indexStormtrooper != -1){
            System.out.println("Indice do primeiro Stormtrooper: " + indexStormtrooper);
        } else {
            System.out.println("Stormtrooper não está na lista");
        }
    }
    public static void Example06(){
        System.out.println("==== Slicing de Listas ====");
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("Lista original: " + list);

        List<Integer> subset = list.subList(1,4);//Adquire os valores de índice 1 até 3 [1, 2, 3] da Lista original (o último não é contabilizado)
        System.out.println("Subconjunto [1:4]: " + subset);
        List<Integer> firstElements = list.subList(0,2); //Adquire os dois primeiros valores da lista, imprimindo [0, 1]
        System.out.println("Primeiros 2 elementos: " + firstElements);
        List<Integer> elementsAfterNbr2 = list.subList(2, list.size());//Adquire os valores do índice 2 até o final da lista
        System.out.println("Elementos a partir do índice 2: " + elementsAfterNbr2);
        ArrayList<Integer> evenList = new ArrayList<>();
        for (int x = 0; x <  list.size(); x ++){
            if (x % 2 == 0) {
                evenList.add(list.get(x));
            }
        }
        System.out.println("Elementos pares (alternados): " + evenList);
        ArrayList<Integer> evenSubset = new ArrayList<>();
        for (int x = 0; x < 8; x +=2){
            evenSubset.add(list.get(x));
        }
        System.out.println("Subconjunto alternado: " + evenSubset);

    }
    public static void Example07(){
        
        ArrayList<Integer> doubleClassic = new ArrayList<>();
        for (int number = 0; number < 5; number++){
            int doubleMultipliyer = number * 2;
            doubleClassic.add(doubleMultipliyer);
        }
        System.out.println("Dobro com 'For' tradicional: " + doubleClassic);

        ArrayList<Integer> doubleWithStream = IntStream.range(0, 5)
                .map(x -> x * 2)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println("Dobro com list comprehension (Stream): " + doubleWithStream);

        System.out.println("Dobro com list comprehension (enxuto): " + IntStream.range(0, 5)
                .map(x -> x * 2)
                .boxed()
                .toList()
        );
    }
    public static void Example08(){
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(4, 5, 67, 80, 222, 45, 90));
        System.out.println("Lista de Números: " + numbers);

        int size = numbers.size();
        System.out.println("O número de elementos da lista é: " + size);

        int higherValue = Collections.max(numbers); //Collections.max() obtem o maior valor da lista
        System.out.println("O maior valor da lista é: " + higherValue);

        int lowerValue = Collections.min(numbers); //Collections.min() obtem o menor valor da lista
        System.out.println("O menor valor da lista é: " + lowerValue);

        int totalValue = 0;
        for (int num : numbers){
            totalValue += num; //Soma manual dos valores da lista com loop for
        }
        System.out.println("A soma dos elementos da lista é: " + totalValue);
    }
//=======================================================================================================================//
//===================================== PROGRAMA COM MENU INTERATIVO ====================================================//
//=======================================================================================================================//

    public static void crudMenu(){
        Scanner input = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int option;
        do {
            System.out.println("==== MENU DO SISTEMA DE LISTA ====");
            System.out.println("==== 1. Adicionar item ====");
            System.out.println("==== 2. Remover item ====");
            System.out.println("==== 3. Alterar item ====");
            System.out.println("==== 4. Listar itens ====");
            System.out.println("==== 5. Limpar Lista ====");
            System.out.println("==== 6. Sair do Sistema ====");
            System.out.println("===================================");
            System.out.println("Escolha uma opção: ");
            option = input.nextInt();
            input.nextLine();
            switch (option){
                case 1:
                    addToList(list, input);
                    break;

                case 2:
                    removeFromList(list, input);
                    break;

                case 3:
                    editFromList(list, input);
                    break;
                case 4:
                    showList(list);
                    break;

                case 5:
                    clearList(list);
                    break;

                case 6:
                    System.out.println("Saindo do sistema");
                    break;

                default:
                    System.out.println("Opção Inválida");

            }
        }while(option != 6);
    }
    public static void addToList(ArrayList<String> list, Scanner input){ //Adiciona itens à lista
        System.out.println("Digite o item que deseja adicionar: ");
        String item = input.nextLine();
        list.add(item.toUpperCase());
        System.out.println(item + " adicionado(a) com sucesso!");
    }
    public static void removeFromList(ArrayList<String> list, Scanner input){ //Remove itens da lista
       if (list.isEmpty()){
           System.out.println("A lista está vazia");
       }else {
           System.out.println("Digite o nome do item que deseja remover: ");
           String RemovedItem = input.nextLine();
           if (list.remove(RemovedItem.toUpperCase())){
               System.out.println("Item " + RemovedItem + " removido");
           }else {
               System.out.println("Item não encontrado na lista");
           }
       }
    }
    public static void editFromList(ArrayList<String> list, Scanner input){ //Edita itens da lista
        if (list.isEmpty()){
            System.out.println("A lista está vazia");
        }else {
            System.out.println("Digite o nome do item que deseja alterar: ");
            String edittedItem = input.nextLine();
            if (list.contains(edittedItem.toUpperCase())) {
                System.out.println("Digite o novo nome do item: ");
                String newItem = input.nextLine();
                int index = list.indexOf(edittedItem.toUpperCase());
                list.set(index, newItem.toUpperCase());
                System.out.println("Item alterado com sucesso");
            }else{
                System.out.println("Item não encontrado na lista");
            }
        }
    }
    public static void showList(ArrayList<String> list){ //Imprime a lista
        if (list.isEmpty()) {
            System.out.println("Lista vazia");
        }else{
            System.out.println("Lista completa: ");
            for (int x = 0; x < list.size(); x ++) {
                System.out.println((x + 1) + " - " + list.get(x));
            }
        }
    }
    public static void clearList(ArrayList<String> list){
        list.clear();
        System.out.println("A sua lista está vazia agora");
    }

    //============================================================================================//

    public static void nameList(){
        Scanner input = new Scanner(System.in);
        ArrayList<String> nameList = new ArrayList<>();
        String option = "continuar";
        do {
            System.out.println("Digite um nome para a lista: ");
            String name = input.nextLine();
            nameList.add(name);
            System.out.println("Lista atualizada: ");
            for (int x = 0; x < nameList.size(); x++){
                System.out.println((x + 1) + ". " + nameList.get(x));
            }
            System.out.println("Deseja continuar com a lista? ");
            System.out.println("Para manter, digite 'continuar' | Para sair, digite 'sair'");
            option = input.nextLine();

        } while(option.equalsIgnoreCase("continuar"));
    }

    //========================================================================================================//

    public static void listSum(){
        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(5, 10, 20, 15, 30));
        int totalValue = 0;
        for (int x = 0; x < numberList.size(); x++){
            totalValue += numberList.get(x);
        }

        System.out.println("Lista: " + numberList);
        System.out.println("Valor do somatório da lista: " + totalValue);

    }

    //=========================================================================================================//

    public static void nameSearch(){
        Scanner input = new Scanner(System.in);
        ArrayList<String> nameList = new ArrayList<>(Arrays.asList("HUNTER", "HYDE", "MATTHEW", "LUKE", "JOHN"));
        System.out.println("Insira o nome que deseja consultar na lista: ");
        String nameSearch = input.nextLine();
          if (nameList.contains(nameSearch.toUpperCase())){
              System.out.println("Nome " + nameSearch + " encontrado");
          }else {
              System.out.println("Este nome não está na lista");
          }
    }

    //=========================================================================================================//

    public static void findBiggestNumber() {
        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(45, 23, 89, 12, 67, 34));
        int highierValue = Collections.max(numberList);
        System.out.println("O maior valor da lista é: " + highierValue);
    }

    public static void removeRepeatedNames(){

        Scanner input = new Scanner(System.in);

        ArrayList<String> nameList = new ArrayList<>();

        ArrayList<String> uniqueNames = new ArrayList<>();

        for (int x = 0; x < 5; x++){
            System.out.println("Digite o nome " + (x + 1) + ": ");

            String name = input.nextLine();

            nameList.add(name);
        }
        for (String name : nameList){
            if (!uniqueNames.contains(name)){
                uniqueNames.add(name);
            }
        }
        System.out.println("Nomes sem repetição: " + uniqueNames);
    }

    public static void main(String[] args) {
        crudMenu();
    }
}
