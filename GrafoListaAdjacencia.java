public class GrafoListaAdjacencia implements Grafo {
    String[] vertices;

    // A lista de de adjacências é implementada a partir de uma ArrayList de ArrayLists
    ArrayList<ArrayList<String>> adjacencias;

    // O tamanho do grafo é o número de arestas
    int tamanho;

    // Construtor do grafo
    public GrafoListaAdjacencia() {
        this.vertices = new String[0];
        this.adjacencias = new ArrayList<ArrayList<String>>();
        this.tamanho = 0;
    }

    // Método para adicionar um vértice ao grafo
    public void adicionarVertice(String vertice){
        
    }

}
