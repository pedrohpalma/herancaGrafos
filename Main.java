import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // grafoLista = new GrafoListaAdjacencia();
        GrafoMatrizAdjacencia grafoMatriz = new GrafoMatrizAdjacencia();
        // GrafoPonderadoMatrizAdjacencia grafoPonderado = new
        // GrafoPonderadoMatrizAdjacencia();

        while (true) {
            String linha = sc.nextLine().trim();
            String v1 = null;
            String v2 = null;
            int i = 0;

            if (linha.isEmpty())
                continue;
            String[] partes = linha.split("\\s+");
            String comando = partes[0];
            if (partes.length > 1) {
                v1 = partes[1];
                if (partes.length > 2) {
                    v2 = partes[2];
                    if (partes.length > 3) {
                        i = Integer.parseInt(partes[3]);
                    }
                }
            }
            switch (comando) {
                case "i":

                    grafoMatriz.adicionarAresta(v1, v2);
                    // colocar outros tipos
                    break;

                case "d":
                    if (partes.length == 2) {
                        grafoMatriz.removerVertice(v1);
                    }
                    if (partes.length == 3) {
                        grafoMatriz.removerAresta(v1, v2);
                    }
                    break;

                case "p":
                    System.out.println(grafoMatriz.toString());
                    break;
                default:
                    break;
            }
        }
    }

}
