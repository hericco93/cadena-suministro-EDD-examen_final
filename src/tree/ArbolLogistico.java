package tree;

import model.ElementoLogistico;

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
}