import java.util.*;


public class SetExamples {

    public static void Example01(){

        Set<String> starWarsTroops = new HashSet<>();
        starWarsTroops.add("Stormtrooper".toUpperCase());
        starWarsTroops.add("Rebel".toUpperCase());
        starWarsTroops.add("Jedi".toUpperCase());
        starWarsTroops.add("Stormtrooper".toUpperCase());
        starWarsTroops.add("Sith".toUpperCase());

        System.out.println("Tropas de Star Wars: " + starWarsTroops);

        if (starWarsTroops.contains("Stormtrooper".toUpperCase())){
            System.out.println("Stormtrooper foi identificado");
        }

        starWarsTroops.remove("Jedi".toUpperCase());

        System.out.println("Após remover Jedis: " + starWarsTroops);

        if(starWarsTroops.contains("Sith".toUpperCase())){
            starWarsTroops.remove("Sith".toUpperCase());
            starWarsTroops.add("Mandalorian".toUpperCase());
        }
        System.out.println("Após editar Sith para Mandalorian: " + starWarsTroops);

        Set<String> filteredTroops = new HashSet<>();

        for (String troop : starWarsTroops){
            if (troop.startsWith("M".toUpperCase())){
                filteredTroops.add(troop);
            }
        }

        Set<String> starTroops2 = new HashSet<>();
        starTroops2.add("Ewook".toUpperCase());
        starTroops2.add("Stormtrooper".toUpperCase());
        starTroops2.add("Clone".toUpperCase());
        starTroops2.add("Jedi".toUpperCase());
        starTroops2.add("Mandalorian".toUpperCase());
        System.out.println("Lista filtrada com tropas iniciadas com M: " + filteredTroops);

        Set<String> sameElements = new HashSet<>(starWarsTroops);
        sameElements.retainAll(starTroops2);
        System.out.println("Interseção das listas de tropas 1 e 2: " + sameElements);
        Set<String> differentElements = new HashSet<>(starWarsTroops);

        differentElements.removeAll(starTroops2);
        System.out.println("Elementos similares entre 1 e 2 removidos na lista 1: " + differentElements);

        starWarsTroops.clear();
        System.out.println("Lista StarWarsToops limpa: " + starWarsTroops);
    }
    //==================================================================================//
    //================================ Menu Interativo =================================//
    //==================================================================================//
    public static void setMenu(){

        Set<String> listSet = new HashSet<>();

        Scanner input = new Scanner(System.in);

        int option;

        do {
            System.out.println("===== Menu Interativo =====");
            System.out.println("1. Adicionar Elemento");
            System.out.println("2. Remover Elemento");
            System.out.println("3. Editar Elemento");
            System.out.println("4. Listar todos os elementos");
            System.out.println("5. Limpar Lista");
            System.out.println("0. Sair do sistema");
            System.out.println("Digite sua opção: ");
            option = input.nextInt();
            input.nextLine();

            switch (option){
                case 1:
                    setAdd(listSet, input);
                    break;

                case 2:
                    setRemove(listSet, input);
                    break;

                case 3:
                    setEdit(listSet,input);
                    break;

                case 4:
                    showList(listSet, input);
                    break;

                case 5:
                    clearList(listSet, input);
                    break;

                case 0:
                    System.out.println("Saindo do sistema");
                    break;

                default:
                    System.out.println("Insira uma entrada válida");
                    break;
            }


        }while(option != 0);

    }
    public static void setAdd(Set<String> listSet, Scanner input) {

            System.out.println("Digite o nome do elemento que deseja adicionar: ");

            String newElement = input.nextLine();
            if (listSet.add(newElement.toUpperCase())) {
                System.out.println("Elemento adicionado com sucesso!");
            } else {
                System.out.println("Elemento já existe no conjunto.");
            }
    }
    public static void setRemove(Set<String> listSet, Scanner input) {
        if (listSet.isEmpty()){
            System.out.println("A lista está vazia");
        }else {
            System.out.println("Digite o nome do elemento que deseja remover: ");
            String targetElement = input.nextLine();
            if (listSet.remove(targetElement.toUpperCase())) {
                System.out.println("Elemento removido com sucesso!");
            } else {
                System.out.println("Elemento não existe no conjunto.");
            }
        }
    }
    public static void setEdit(Set<String> listSet, Scanner input) {
        if (listSet.isEmpty()){
            System.out.println("A lista está vazia");
        }else {
            System.out.println("Digite o nome do elemento que deseja editar: ");
            String oldElement = input.nextLine();
            if (listSet.contains(oldElement.toUpperCase())) {
                System.out.println("Digite o novo item: ");
                String newElement = input.nextLine();
                listSet.remove(oldElement.toUpperCase());
                listSet.add(newElement.toUpperCase());
                System.out.println("Elemento alterado com sucesso");
            } else {
                System.out.println("Elemento não existe no conjunto.");
            }
        }
    }
    public static void showList(Set<String> listSet, Scanner input) {
        if (listSet.isEmpty()){
            System.out.println("A lista está vazia");
        }else {
            System.out.println("Lista completa: " + listSet);
        }
    }
    public static void clearList(Set<String> listSet, Scanner input) {
        if (listSet.isEmpty()){
            System.out.println("A lista está vazia");
        }else {
            listSet.clear();
            System.out.println("Lista limpa!");
        }
    }

    public static void setWordGame(){
        Set<String> wordList = new HashSet<>();
        Scanner input = new Scanner(System.in);
        while (true) {

            System.out.println("Digite uma palavra: ");
            String option = input.nextLine();
            if (option.equalsIgnoreCase("SAIR")) break;
            if (wordList.add(option.toUpperCase())){
                System.out.println("Palavra adicionada: " + option);
            }else {
                System.out.println("Palavra já insirida");
            }
        }
        System.out.println("Resultado:");
        System.out.println("Palavras digitadas: " + wordList);
        System.out.println("Palavras únicas: " + wordList.size());
        Set<String> inOrder = new TreeSet<>(wordList);
        System.out.println("Palavras em ordem alfabética: ");
        System.out.println(inOrder);
        System.out.println("Digite uma palavra para verificar se ela está na lista");
        String search = input.nextLine().toUpperCase();
        if (wordList.contains(search)){
            System.out.println("A palavra " + search + " está na lista");
        }else {
            System.out.println("Palavra não encontrada");
        }
        input.close();
    }

    public static void numberChoice(){
        Set <Integer> numberList = new HashSet<>(6);
        Scanner input = new Scanner(System.in);
        int counter = 0;
        while(true){
            System.out.println("Números inseridos até agora: " + numberList.size());
            System.out.println("Digite UM valor de 1 até 60");
            int userChoice = input.nextInt();
            if (userChoice > 60 || userChoice < 1){
                System.out.println("Valor inválido");
            }else if (numberList.contains(userChoice)){
                System.out.println("Valor já está na lista");
            }else {
                numberList.add(userChoice);
                System.out.println("Número adicionado");
                counter ++;
            }
            if (counter == 6) break;
        }
        Set<Integer> growingOrder = new TreeSet<>(numberList);
        System.out.println("Números em ordem crescente: ");
        System.out.println(growingOrder);
    }

    public static void mapKey(){
        Map<Integer, String> products = new HashMap<>();
        products.put(1, "DDM4 MK18 Mod 1");
        products.put(2, "HK416 DEVGRU");
        products.put(3, "BCM BFH 11.5'");
        products.put(4, "TTI 2011 Pit Viper");

        System.out.println("Produtos: " + products);

        String product = products.get(2);
        System.out.println("Produto com ID 2: " + product);

        if (products.containsKey(3)){
            System.out.println("O ID 3 existe no MAP ");
        }
        if (products.containsValue("DDM4 MK18 Mod 1")){
            System.out.println("O produto 'DDM4 MK18 Mod 1 está cadastrado");
        }
        products.put(5, "Glock 17 9mm");
        System.out.println("Após atualização: " + products);

        products.remove(2);
        System.out.println("Depois de remover o item de ID 2: " + products);

        System.out.println("\n==== Lista de Produtos ====");
        for (Map.Entry<Integer, String> entry : products.entrySet()){
            System.out.println("ID: " + entry.getKey() + " -> Produto: " + entry.getValue());
        }
        System.out.println("Chaves: "  + products.keySet());
        System.out.println("Valores: " + products.values());

        products.clear();
        System.out.println("Após limpar o Map: " + products);

    }

    public static void mapWordsPortuguese(){
        Map<Integer, String> wordsPtBR = new HashMap<>();
        wordsPtBR.put(1, "Carro");
        wordsPtBR.put(2, "Refrigerante");
        wordsPtBR.put(3, "Pintura");
        wordsPtBR.put(4, "Bíblia");
        wordsPtBR.put(5, "Academia");

        Map<Integer, String> wordsEnUs = new HashMap<>();

            wordsEnUs.put(1 , "Car");
            wordsEnUs.put(2, "Soda");
            wordsEnUs.put(3, "Painting");
            wordsEnUs.put(4, "Bible");
            wordsEnUs.put(5, "Gym");


             for (Map.Entry<Integer, String> entry : wordsPtBR.entrySet()) {
                 int key = entry.getKey();
                 String wordPtBr= entry.getValue();
                 String wordEnUS = wordsEnUs.get(key);
                     System.out.println("Palavra em português: " + entry.getValue() + " | Palavra em inglês: " + wordEnUS);
                 }
             int key = 4;
        System.out.println("Tradução da palavra " + wordsEnUs.get(key) + ": " + wordsPtBR.get(key));
        wordsPtBR.remove(2);
        wordsEnUs.remove(2);
        System.out.println("Listas atualizadas: ");
        System.out.println("Inglês: ");
        for (Map.Entry<Integer, String> entry : wordsEnUs.entrySet()){
            System.out.println("ID: " + entry.getKey() + " -> Palavra: " + entry.getValue());
        }
        System.out.println("Português: ");
        for (Map.Entry<Integer, String> entry : wordsPtBR.entrySet()){
            System.out.println("ID: " + entry.getKey() + " -> Palavra: " + entry.getValue());
        }
    }

    public static void main(String[] args){

        mapWordsPortuguese();

           }
}
