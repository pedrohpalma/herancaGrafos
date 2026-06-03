public class Main {
    public static void main(String[] args) {
        GrafoListaAdjacencia grafoLista = new GrafoListaAdjacencia();
        GrafoMatrizAdjacencia grafoMatriz = new GrafoMatrizAdjacencia();
        GrafoPonderadoMatrizAdjacencia grafoPonderadoMatriz = new GrafoPonderadoMatrizAdjacencia();

        // Leitura dos comandos do stdin
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            String[] partes = input.split(" ");
            String comando = partes[0];

            switch (comando){
                // Comando de inserção
                case "i":
                    // Parâmetros da inserção
                    String origem = partes[1];
                    String destino = partes[2];
                    int peso = Integer.parseInt(partes[3]);

                    grafoLista.inserirAresta(origem, destino);
                    grafoMatriz.inserirAresta(origem, destino);
                    grafoPonderadoMatriz.inserirAresta(origem, destino, peso);
                    break;
                
                // Comando de remoção
                case "d":
                    // Parâmetros da remoção
                    String v1 = partes[1];
                    String v2 = partes[2];
                    
                    // Se o comando tiver apenas 2 partes, é para remover um vértice
                    if (partes[2] == null) {
                        grafoLista.removerVertice(origem);
                        grafoMatriz.removerVertice(origem);
                        grafoPonderadoMatriz.removerVertice(origem);
                    } 
                    // Se o comando tiver 3 partes, é para remover uma aresta
                    else {
                        grafoLista.removerAresta(origem, destino);
                        grafoMatriz.removerAresta(origem, destino);
                        grafoPonderadoMatriz.removerAresta(origem, destino);
                    }
                    break;
                
                // Comando de impressão
                case "p":
                    System.out.println(grafoLista.toString());
                    System.out.println(grafoMatriz.toString());
                    System.out.println(grafoPonderadoMatriz.toString());
                    break;
                default:
                    System.out.println("Comando inválido!"); 
            }
        }
        scanner.close();
    }
}
