package graph;

import model.UbicacionRed;
import java.util.*;

public class GrafoLogistico {
    private Map<String, UbicacionRed> vertices;
    private Map<String, List<Edge>> adyacencias;

    public GrafoLogistico() {
        this.vertices = new HashMap<>();
        this.adyacencias = new HashMap<>();
    }

    // Agregar un vértice
    public boolean agregarVertice(UbicacionRed ubicacion) {
        String id = ubicacion.getId().toUpperCase();
        if (vertices.containsKey(id)) {
            return false;
        }
        vertices.put(id, ubicacion);
        adyacencias.put(id, new ArrayList<>());
        return true;
    }

    // Eliminar un vértice y todas las conexiones que dependan de él
    public boolean eliminarVertice(String id) {
        String clave = id.toUpperCase();
        if (!vertices.containsKey(clave)) {
            return false;
        }
        vertices.remove(clave);
        adyacencias.remove(clave);

        // Eliminar aristas entrantes hacia este vértice desde otros vértices
        for (List<Edge> lista : adyacencias.values()) {
            lista.removeIf(edge -> edge.getDestino().getId().equalsIgnoreCase(clave));
        }
        return true;
    }

    // Agregar conexión dirigida con peso (distancia en km)
    public boolean agregarConexion(String idOrigen, String idDestino, double distanciaKm) {
        String origen = idOrigen.toUpperCase();
        String destino = idDestino.toUpperCase();

        if (!vertices.containsKey(origen) || !vertices.containsKey(destino) || origen.equals(destino)) {
            return false;
        }
        if (existeConexionDirecta(origen, destino)) {
            return false; // Evita duplicar la misma ruta
        }

        adyacencias.get(origen).add(new Edge(vertices.get(destino), distanciaKm));
        return true;
    }

    // Eliminar conexión dirigida
    public boolean eliminarConexion(String idOrigen, String idDestino) {
        String origen = idOrigen.toUpperCase();
        String destino = idDestino.toUpperCase();

        if (!adyacencias.containsKey(origen)) {
            return false;
        }
        return adyacencias.get(origen).removeIf(edge -> edge.getDestino().getId().equalsIgnoreCase(destino));
    }

    // Consultar conexiones salientes (vecinos)
    public List<Edge> consultarConexiones(String id) {
        return adyacencias.getOrDefault(id.toUpperCase(), Collections.emptyList());
    }

    // Verificar si existe conexión directa
    public boolean existeConexionDirecta(String idOrigen, String idDestino) {
        List<Edge> lista = adyacencias.get(idOrigen.toUpperCase());
        if (lista == null) return false;
        for (Edge edge : lista) {
            if (edge.getDestino().getId().equalsIgnoreCase(idDestino)) {
                return true;
            }
        }
        return false;
    }

    // Grado de salida (rutas que salen de esta ubicación)
    public int gradoSalida(String id) {
        List<Edge> lista = adyacencias.get(id.toUpperCase());
        return lista == null ? -1 : lista.size();
    }

    // Grado de entrada (rutas que llegan a esta ubicación)
    public int gradoEntrada(String id) {
        String clave = id.toUpperCase();
        if (!vertices.containsKey(clave)) return -1;

        int contador = 0;
        for (List<Edge> lista : adyacencias.values()) {
            for (Edge edge : lista) {
                if (edge.getDestino().getId().equalsIgnoreCase(clave)) {
                    contador++;
                }
            }
        }
        return contador;
    }

    public UbicacionRed obtenerVertice(String id) {
        return vertices.get(id.toUpperCase());
    }

    public Collection<UbicacionRed> obtenerTodosLosVertices() {
        return vertices.values();
    }

    public int contarAristas() {
        int total = 0;
        for (List<Edge> lista : adyacencias.values()) {
            total += lista.size();
        }
        return total;
    }

    // Recorrido BFS (Anchura - usa Cola)
    public List<UbicacionRed> recorridoBFS(String idInicio) {
        List<UbicacionRed> resultado = new ArrayList<>();
        String inicio = idInicio.toUpperCase();
        if (!vertices.containsKey(inicio)) return resultado;

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        visitados.add(inicio);
        cola.offer(inicio);

        while (!cola.isEmpty()) {
            String actualId = cola.poll();
            resultado.add(vertices.get(actualId));

            for (Edge edge : adyacencias.get(actualId)) {
                String vecinoId = edge.getDestino().getId().toUpperCase();
                if (!visitados.contains(vecinoId)) {
                    visitados.add(vecinoId);
                    cola.offer(vecinoId);
                }
            }
        }
        return resultado;
    }

    // Recorrido DFS (Profundidad - recursivo)
    public List<UbicacionRed> recorridoDFS(String idInicio) {
        List<UbicacionRed> resultado = new ArrayList<>();
        String inicio = idInicio.toUpperCase();
        if (!vertices.containsKey(inicio)) return resultado;

        Set<String> visitados = new HashSet<>();
        dfsRecursivo(inicio, visitados, resultado);
        return resultado;
    }

    private void dfsRecursivo(String actualId, Set<String> visitados, List<UbicacionRed> resultado) {
        visitados.add(actualId);
        resultado.add(vertices.get(actualId));

        for (Edge edge : adyacencias.get(actualId)) {
            String vecinoId = edge.getDestino().getId().toUpperCase();
            if (!visitados.contains(vecinoId)) {
                dfsRecursivo(vecinoId, visitados, resultado);
            }
        }
    }
}