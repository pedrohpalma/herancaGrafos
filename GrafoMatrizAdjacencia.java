import java.util.ArrayList;
import java.util.HashMap;

public class GrafoMatrizAdjacencia extends Grafo {

    private HashMap<String, Integer> hashMap;
    private ArrayList<ArrayList<Integer>> matrix;

    public GrafoMatrizAdjacencia() {
        matrix = new ArrayList<>();
        hashMap = new HashMap<>();
    }

    @Override
    public void adicionarVertice(String vertice) {
        if (hashMap.containsKey(vertice)) {
            return;
        }

        int newIndex = matrix.size();
        hashMap.put(vertice, newIndex);

        for (ArrayList<Integer> row : matrix) {
            row.add(0);
        }

        ArrayList<Integer> newRow = new ArrayList<>();
        for (int i = 0; i <= newIndex; i++) {
            newRow.add(0);
        }
        matrix.add(newRow);
    };

    public void removerVertice(String vertice) {
        Integer index = hashMap.get(vertice);
        if (index == null) {
            return;
        }
        matrix.remove((int) index);
        for (ArrayList<Integer> row : matrix) {
            row.remove((int) index);
        }
        hashMap.remove(vertice);
        for (String verticeAntigo : hashMap.keySet()) {
            if (hashMap.get(verticeAntigo) > index) {
                hashMap.put(verticeAntigo, hashMap.get(verticeAntigo) - 1);
            }
        }

    };

    @Override
    public void adicionarAresta(String origem, String destino) {
        if (!hashMap.containsKey(origem)) {
            this.adicionarVertice(origem);
        }
        if (!hashMap.containsKey(destino)) {
            this.adicionarVertice(destino);
        }

        int i = hashMap.get(origem);
        int j = hashMap.get(destino);

        matrix.get(i).set(j, 1); // nao faz verificacao porque ia gastar mais duas funçoes por chamada
        matrix.get(j).set(i, 1);

    };

    @Override
    public void removerAresta(String origem, String destino) {
        if (!hashMap.containsKey(origem) || !hashMap.containsKey(destino)) {
            throw new IllegalArgumentException("Vertex does not exist");
        }

        int i = hashMap.get(origem);
        int j = hashMap.get(destino);

        matrix.get(i).set(j, 0);
        matrix.get(j).set(i, 0);
    };

    @Override
    public boolean existeVertice(String vertice) {
        return hashMap.containsKey(vertice);
    };

    @Override
    public boolean existeAresta(String origem, String destino) {
        if (!hashMap.containsKey(origem) || !hashMap.containsKey(destino)) {
            return false;
        }

        int i = hashMap.get(origem);
        int j = hashMap.get(destino);

        if (matrix.get(i).get(j) == 1 && matrix.get(j).get(i) == 1) {
            return true;
        }
        return false;
    };

    @Override
    public int grau(String vertice) {
        int index = hashMap.size();
        int verticeIndex = hashMap.get(vertice);
        int contador = 0;

        for (int i = 0; i <= index; i++) {
            if (matrix.get(i).get(verticeIndex) == 1) {
                contador++;
            }
        }
        return contador;
    };

    @Override
    public int ordem() {
        return hashMap.size();
    }

    @Override
    public int tamanho() {
        int size = hashMap.size();
        int contador = 0;
        for (int i = 0; i <= size; i++) {
            for (int j = i + 1; j <= size; j++) {
                if (matrix.get(i).get(j) == 1) {
                    contador++;
                }
            }
        }
        return contador;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("graph {\n");

        String[] vertices = new String[hashMap.size()];

        // index -> vertex name
        for (String vertex : hashMap.keySet()) {
            vertices[hashMap.get(vertex)] = vertex;
        }

        for (int i = 0; i < matrix.size(); i++) {
            for (int j = i + 1; j < matrix.size(); j++) {
                if (matrix.get(i).get(j) == 1) {
                    sb.append("    \"")
                            .append(vertices[i])
                            .append("\" -- \"")
                            .append(vertices[j])
                            .append("\";\n");
                }
            }
        }

        sb.append("}");

        return sb.toString();

    }
}
