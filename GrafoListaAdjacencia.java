import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class GrafoListaAdjacencia extends Grafo {
    private HashMap<String, HashSet<String>> adjacencias;

    // O tamanho do grafo é o número de arestas
    private int tamanho;

    // Construtor do grafo
    public GrafoListaAdjacencia() {
        this.adjacencias = new HashMap<String, HashSet<String>>();
        this.tamanho = 0;
    }

    // Método para adicionar um vértice ao grafo
    @Override
    public void adicionarVertice(String vertice) {
        if (vertice == null) {
            return;
        }

        if (this.adjacencias.containsKey(vertice)) {
            return;
        }

        this.adjacencias.put(vertice, new HashSet<String>());
    }

    // Método para remover um vértice do grafo
    @Override
    public void removerVertice(String vertice) {
        if (!this.adjacencias.containsKey(vertice)) {
            return;
        }

        // Remove primeiro as arestas ligadas a esse vértice
        int grauDoVertice = this.adjacencias.get(vertice).size();
        this.tamanho -= grauDoVertice;

        // Remove o vértice
        this.adjacencias.remove(vertice);

        // Remove o vértice das listas dos outros vértices
        for (Set<String> vizinhos : this.adjacencias.values()) {
            vizinhos.remove(vertice);
        }
    }

    // Método para adicionar uma aresta ao grafo
    @Override
    public void adicionarAresta(String origem, String destino) {
        if (origem == null || destino == null) {
            return;
        }

        if (!this.adjacencias.containsKey(origem)) {
            this.adicionarVertice(origem);
        }

        if (!this.adjacencias.containsKey(destino)) {
            this.adicionarVertice(destino);
        }

        // Só aumenta o tamanho se a aresta ainda não existia
        if (!this.adjacencias.get(origem).contains(destino)) {
            this.adjacencias.get(origem).add(destino);
            this.adjacencias.get(destino).add(origem);
            this.tamanho++;
        }
    }

    // Método para remover uma aresta do grafo
    @Override
    public void removerAresta(String origem, String destino) {
        if (!this.adjacencias.containsKey(origem) || !this.adjacencias.containsKey(destino)) {
            return;
        }

        if (!this.adjacencias.get(origem).contains(destino)) {
            return;
        }

        this.adjacencias.get(origem).remove(destino);
        this.adjacencias.get(destino).remove(origem);
        this.tamanho--;
    }

    // Método para verificar se um vértice existe no grafo
    @Override
    public boolean existeVertice(String vertice) {
        return this.adjacencias.containsKey(vertice);
    }

    // Método para verificar se uma aresta existe no grafo
    @Override
    public boolean existeAresta(String origem, String destino) {
        if (!this.adjacencias.containsKey(origem) || !this.adjacencias.containsKey(destino)) {
            return false;
        }

        return this.adjacencias.get(origem).contains(destino);
    }

    // Método para calcular o grau de um vértice
    @Override
    public int grau(String vertice) {
        if (!this.adjacencias.containsKey(vertice)) {
            return -1;
        }

        return this.adjacencias.get(vertice).size();
    }

    // Método para calcular a ordem do grafo
    @Override
    public int ordem() {
        return this.adjacencias.size();
    }

    // Método para calcular o tamanho do grafo
    @Override
    public int tamanho() {
        return this.tamanho;
    }

    // Método para representar o grafo como uma string compatível com o Graphviz
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("graph {\n");

        List<String> verticesOrdenados = new ArrayList<String>(adjacencias.keySet());
        Collections.sort(verticesOrdenados);

        // primeiro imprime os vertices isolados em ordem alfabética
        for (String vertice : verticesOrdenados) {
            if (adjacencias.get(vertice).isEmpty()) {
                sb.append("    \"")
                        .append(vertice)
                        .append("\";\n");
            }
        }

        // Depois imprime as arestas em ordem alfabetica
        for (String origem : verticesOrdenados) {
            List<String> destinos = new ArrayList<String>(adjacencias.get(origem));
            Collections.sort(destinos);

            for (String destino : destinos) {
                if (origem.compareTo(destino) < 0) {
                    sb.append("    \"")
                            .append(origem)
                            .append("\" -- \"")
                            .append(destino)
                            .append("\";\n");
                }
            }
        }

        sb.append("}");
        return sb.toString();
    }
}