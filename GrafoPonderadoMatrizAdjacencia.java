import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

public class GrafoPonderadoMatrizAdjacencia extends Grafo {

    private HashMap<String, Integer> hashMap; // vai armazenar os vértices(string) associados a seus indices na
                                              // tabela(int)
    private ArrayList<ArrayList<Integer>> matrix; // guarda a existencia de arestas de fato

    public GrafoPonderadoMatrizAdjacencia() {
        matrix = new ArrayList<ArrayList<Integer>>();
        hashMap = new HashMap<String, Integer>();
    }

    @Override
    public void adicionarVertice(String vertice) {
        if (vertice == null) { // verifica se entrada é vazia
            return;
        }

        if (hashMap.containsKey(vertice)) { // verifica se vertice ja existe
            return;
        }

        int newIndex = matrix.size(); // index do novo vertice
        hashMap.put(vertice, newIndex);

        for (ArrayList<Integer> row : matrix) { // adiciona um novo item por linha
            row.add(0);
        }

        ArrayList<Integer> newRow = new ArrayList<Integer>(); // adiciona um novo linha zerada no final
        for (int i = 0; i <= newIndex; i++) {
            newRow.add(0);
        }

        matrix.add(newRow);
    }

    @Override
    public void removerVertice(String vertice) {
        Integer index = hashMap.get(vertice); // pega index do vertice

        if (index == null) { // se nao estiver nao faz nada
            return;
        }

        matrix.remove((int) index); // tira a linha respectiva

        for (ArrayList<Integer> row : matrix) { // tira a coluna respectiva
            row.remove((int) index);
        }

        hashMap.remove(vertice); // tira do hashMap

        for (String verticeAntigo : hashMap.keySet()) { // arruma o indice dos vertices no hashmap
            if (hashMap.get(verticeAntigo) > index) {
                hashMap.put(verticeAntigo, hashMap.get(verticeAntigo) - 1);
            }
        }
    }

    @Override
    public void adicionarAresta(String origem, String destino) {
        adicionarAresta(origem, destino, 1);
    }

    public void adicionarAresta(String origem, String destino, int peso) { // recebe parametro extra peso
        if (origem == null || destino == null) {
            return;
        }

        if (!hashMap.containsKey(origem)) { // se nao tiver algum dos dois vertices, adiciona eles
            this.adicionarVertice(origem);
        }

        if (!hashMap.containsKey(destino)) {
            this.adicionarVertice(destino);
        }

        int i = hashMap.get(origem); // pega os indices dos vertices na matriz
        int j = hashMap.get(destino);

        matrix.get(i).set(j, peso); // seta as arestas com os pesos na matriz
        matrix.get(j).set(i, peso);
    }

    @Override
    public void removerAresta(String origem, String destino) {
        if (!hashMap.containsKey(origem) || !hashMap.containsKey(destino)) { // checa se vertices existem
            return;
        }

        int i = hashMap.get(origem);
        int j = hashMap.get(destino); // pega indices dos vertices

        matrix.get(i).set(j, 0); // seta arestas para 0 na matriz
        matrix.get(j).set(i, 0);
    }

    @Override
    public boolean existeVertice(String vertice) {
        return hashMap.containsKey(vertice);
    }

    @Override
    public boolean existeAresta(String origem, String destino) {
        if (!hashMap.containsKey(origem) || !hashMap.containsKey(destino)) { // checa se vertices existe,
            return false;
        }

        int i = hashMap.get(origem);
        int j = hashMap.get(destino);

        return matrix.get(i).get(j) != 0 && matrix.get(j).get(i) != 0; // verdadeiro se ambos existem, falso se nao
    }

    @Override
    public int grau(String vertice) {
        if (!hashMap.containsKey(vertice)) {
            return -1;
        }

        int verticeIndex = hashMap.get(vertice);
        int contador = 0;

        for (int i = 0; i < matrix.size(); i++) { // checa em todas as linhas se existe aresta entre a linha i e o
                                                  // vertice pedido
            if (matrix.get(i).get(verticeIndex) != 0) {
                contador++;
            }
        }

        return contador;
    }

    @Override
    public int ordem() {
        return hashMap.size(); // n de vertices
    }

    @Override
    public int tamanho() {
        int contador = 0;

        for (int i = 0; i < matrix.size(); i++) {
            for (int j = i + 1; j < matrix.size(); j++) { // checa o triangulo de cima da matriz, contabiliza quando
                                                          // houver aresta
                if (matrix.get(i).get(j) != 0) {
                    contador++;
                }
            }
        }

        return contador;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(); // string builder do res final

        sb.append("graph {\n");

        ArrayList<String> verticesOrdenados = new ArrayList<String>(hashMap.keySet());
        Collections.sort(verticesOrdenados); // salva e ordena a lista dos vertices

        // primeiro imprime os vertices isolados em ordem alfabetica
        for (String vertice : verticesOrdenados) {
            if (grau(vertice) == 0) {
                sb.append("    \"")
                        .append(vertice)
                        .append("\";\n");
            }
        }

        // depois imprime as arestas ponderadas
        for (int i = 0; i < verticesOrdenados.size(); i++) {
            for (int j = i + 1; j < verticesOrdenados.size(); j++) {
                String origem = verticesOrdenados.get(i);
                String destino = verticesOrdenados.get(j);

                int origemIndex = hashMap.get(origem);
                int destinoIndex = hashMap.get(destino);
                int peso = matrix.get(origemIndex).get(destinoIndex);

                if (peso != 0) {
                    sb.append("    \"")
                            .append(origem)
                            .append("\" -- \"")
                            .append(destino)
                            .append("\" [label=\"")
                            .append(peso)
                            .append("\"];\n");
                }
            }
        }

        sb.append("}");

        return sb.toString();
    }
}