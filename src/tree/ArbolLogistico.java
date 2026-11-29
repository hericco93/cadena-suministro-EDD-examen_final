package tree;

import model.ElementoLogistico;
import java.util.ArrayList;
import java.util.List;

public class ArbolLogistico {
    private TreeNode<ElementoLogistico> root;

    public ArbolLogistico(ElementoLogistico rootData) {
        this.root = new TreeNode<>(rootData);
    }

    public TreeNode<ElementoLogistico> getRoot() {
        return root;
    }

    // Buscar un nodo por su ID (recursivo)
    public TreeNode<ElementoLogistico> buscar(String id) {
        return buscarRecursivo(root, id);
    }

    private TreeNode<ElementoLogistico> buscarRecursivo(TreeNode<ElementoLogistico> actual, String id) {
        if (actual == null) return null;
        if (actual.getData().getId().equalsIgnoreCase(id)) {
            return actual;
        }
        for (TreeNode<ElementoLogistico> hijo : actual.getChildren()) {
            TreeNode<ElementoLogistico> encontrado = buscarRecursivo(hijo, id);
            if (encontrado != null) return encontrado;
        }
        return null;
    }

    // Insertar un nuevo elemento bajo un nodo padre específico
    public boolean insertar(String idPadre, ElementoLogistico nuevoElemento) {
        if (buscar(nuevoElemento.getId()) != null) {
            return false; // Ya existe un elemento con ese ID
        }
        TreeNode<ElementoLogistico> padre = buscar(idPadre);
        if (padre == null) {
            return false; // No se encontró el padre
        }
        padre.addChild(new TreeNode<>(nuevoElemento));
        return true;
    }

    // Modificar información de un nodo sin alterar sus relaciones
    public boolean modificar(String id, String nuevoNombre, String nuevaDescripcion) {
        TreeNode<ElementoLogistico> nodo = buscar(id);
        if (nodo == null) return false;

        nodo.getData().setNombre(nuevoNombre);
        nodo.getData().setDescripcion(nuevaDescripcion);
        return true;
    }

    // Eliminar un nodo (Política: impide eliminar la raíz o nodos con hijos activos)
    public String eliminar(String id) {
        if (root != null && root.getData().getId().equalsIgnoreCase(id)) {
            return "ERROR: No se puede eliminar la raíz de la red logística.";
        }
        TreeNode<ElementoLogistico> nodo = buscar(id);
        if (nodo == null) {
            return "ERROR: No se encontró ningún elemento con el ID " + id;
        }
        if (!nodo.getChildren().isEmpty()) {
            return "ERROR: No se puede eliminar '" + nodo.getData().getNombre() +
                    "' porque tiene " + nodo.getChildren().size() + " dependencias activas.";
        }
        nodo.getParent().removeChild(nodo);
        return "OK: Elemento '" + nodo.getData().getNombre() + "' eliminado correctamente.";
    }

    // Consultar hijos directos de un nodo
    public List<ElementoLogistico> consultarHijos(String id) {
        TreeNode<ElementoLogistico> nodo = buscar(id);
        List<ElementoLogistico> hijos = new ArrayList<>();
        if (nodo != null) {
            for (TreeNode<ElementoLogistico> hijo : nodo.getChildren()) {
                hijos.add(hijo.getData());
            }
        }
        return hijos;
    }

    // Consultar el padre directo de un nodo
    public ElementoLogistico consultarPadre(String id) {
        TreeNode<ElementoLogistico> nodo = buscar(id);
        if (nodo != null && nodo.getParent() != null) {
            return nodo.getParent().getData();
        }
        return null;
    }

    // Consultar el nivel de un elemento (la raíz está en nivel 0)
    public int consultarNivel(String id) {
        TreeNode<ElementoLogistico> nodo = buscar(id);
        if (nodo == null) return -1;

        int nivel = 0;
        TreeNode<ElementoLogistico> actual = nodo;
        while (actual.getParent() != null) {
            nivel++;
            actual = actual.getParent();
        }
        return nivel;
    }

    // Calcular la altura total del árbol
    public int calcularAltura() {
        return calcularAlturaRecursivo(root);
    }

    private int calcularAlturaRecursivo(TreeNode<ElementoLogistico> nodo) {
        if (nodo == null) return -1;
        if (nodo.getChildren().isEmpty()) return 0;

        int maxAltura = 0;
        for (TreeNode<ElementoLogistico> hijo : nodo.getChildren()) {
            int alturaHijo = calcularAlturaRecursivo(hijo);
            if (alturaHijo > maxAltura) {
                maxAltura = alturaHijo;
            }
        }
        return maxAltura + 1;
    }
}