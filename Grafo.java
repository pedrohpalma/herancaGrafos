abstract class Grafo {
    public void adicionarVertice(String vertice) {
    };

    public void removerVertice(String vertice) {
    };

    public void adicionarAresta(String origem, String destino) {
    };

    public void removerAresta(String origem, String destino) {
    };

    public boolean existeVertice(String vertice) {
        return true;
    };

    public boolean existeAresta(String origem, String destino) {
        return true;
    };

    public int grau(String vertice) {
        return 1;
    };

    public int ordem() {
        return 1;
    }

    public int tamanho() {
        return 1;
    }

    public String toString() {
        return "a";
    }

}
