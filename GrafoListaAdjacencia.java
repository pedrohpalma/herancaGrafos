public class GrafoListaAdjacencia implements Grafo {
    HashMap<String, HashSet<String>> adjacencias;

    // O tamanho do grafo é o número de arestas
    int tamanho;

    // Construtor do grafo
    public GrafoListaAdjacencia() {
        this.adjacencias = new HashMap<String, HashSet<String>>();
        this.tamanho = 0;
    }

    // Método para adicionar um vértice ao grafo
    public void adicionarVertice(String vertice){
        // Verificar se o vértice já existe
        if (this.adjacencias.containsKey(vertice))
            return;

        // Adicionar o vértice ao array de vértices
        this.adjacencias.put(vertice, new HashSet<String>());
    }

    // Método para remover um vértice do grafo
    public void removerVertice(String vertice){
        // Verificar se o vértice existe
        if (!this.adjacencias.containsKey(vertice)) return;
        
        // Remover o vértice do array de vértices
        this.adjacencias.remove(vertice);

        // Remover o vértice dos vizinhos adjacentes e atualizar o tamanho do grafo
        for (Set<String> vizinhos : this.adjacencias.values()) {
            if (vizinhos.contains(vertice)) {
                vizinhos.remove(vertice);
                this.tamanho--;
            }
        }
    }

    // Método para adicionar uma aresta ao grafo
    public void adicionarAresta(String origem, String destino){
        // Verificar se os vértices existem
        if (!this.adjacencias.containsKey(origem)){
            // Se o vértice de origem não existe, adicioná-lo ao grafo
            this.adjacencias.put(origem, new HashSet<String>());
        }
        if (!this.adjacencias.containsKey(destino)){
            // Se o vértice de destino não existe, adicioná-lo ao grafo
            this.adjacencias.put(destino, new HashSet<String>());
        }
        // Adicionar a aresta entre os vértices de origem e destino
        this.adjacencias.get(origem).add(destino);
        this.adjacencias.get(destino).add(origem);
        this.tamanho++;
    }

    // Método para remover uma aresta do grafo
    public void removerAresta(String origem, String destino){
        // Verificar se os vértices existem
        if (!this.adjacencias.containsKey(origem) || !this.adjacencias.containsKey(destino)) return;

        // Verificar se a aresta existe
        if (!this.adjacencias.get(origem).contains(destino)) return;

        // Remover a aresta entre os vértices de origem e destino
        this.adjacencias.get(origem).remove(destino);
        this.adjacencias.get(destino).remove(origem);
        this.tamanho--;
    }

    // Método para verificar se um vértice existe no grafo
    public boolean existeVertice(String vertice){
        return this.adjacencias.containsKey(vertice);
    }

    // Método para verificar se uma aresta existe no grafo
    public boolean existeAresta(String origem, String destino){
        // Verificar se os vértices existem
        if (!this.adjacencias.containsKey(origem) || !this.adjacencias.containsKey(destino)) return false;
        // Verificar se a aresta existe
        return this.adjacencias.get(origem).contains(destino);
    }

    // Método para calcular o grau de um vértice
    public int grau(String vertice){
        // Verificar se o vértice existe
        if (!this.adjacencias.containsKey(vertice)) return -1;
        // Retornar o número de vizinhos adjacentes ao vértice
        return this.adjacencias.get(vertice).size();
    }

    // Método para calcular a ordem do grafo
    public int ordem(){
        // Retornar o número de vértices no grafo
        return this.adjacencias.size();
    }

    // Método para calcular o tamanho do grafo
    public int tamanho(){
        // Retornar o número de arestas no grafo
        return this.tamanho;
    }

    // Método para representar o grafo como uma string compatível com o Graphviz
    public String toString(){
        // Criando listas para armazenar os vértices e as arestas do grafo em ordem alfabética
        List<String> origens = new ArrayList<String>(adjacencias.keySet());
        Collections.sort(origens);
        for (String origem: origens){
            List<String> destinos = new ArrayList<String>(adjacencias.get(origem));
            Collections.sort(destinos);
        }

        StringBuilder sb = new StringBuilder();

        sb.append("graph {\n");
        for (String origem: origens){
            for (String destino: adjacencias.get(origem)){
                if (origem.compareTo(destino) < 0){
                    sb.append("    " + "\"" + origem + "\"" + " -- " + "\"" + destino + "\"" + ";\n");
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }
}