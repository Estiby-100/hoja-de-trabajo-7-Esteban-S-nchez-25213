// Clase: BST
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

public class BST<E extends Comparable<E>> {
    protected BinaryTree<E> root;

    public BST() {
        root = new BinaryTree<>();
    }

    
    protected BinaryTree<E> locate(BinaryTree<E> node, E value) {
        if (node.isEmpty()) return node;

        int cmp = value.compareTo(node.getValue());

        if (cmp == 0) return node;

        if (cmp < 0) {
            if (node.getLeft() == null) return node;
            return locate(node.getLeft(), value);
        } else {
            if (node.getRight() == null) return node;
            return locate(node.getRight(), value);
        }
    }

    
    public void insert(E value) {
        if (root.isEmpty()) {
            root.setValue(value);
            return;
        }

        BinaryTree<E> target = locate(root, value);
        int cmp = value.compareTo(target.getValue());

        if (cmp == 0) return; 

        BinaryTree<E> newNode = new BinaryTree<>(value);
        if (cmp < 0) {
            target.setLeft(newNode);
        } else {
            target.setRight(newNode);
        }
    }

    
    public BinaryTree<E> search(E value) {
        if (root.isEmpty()) return null;
        BinaryTree<E> result = locate(root, value);
        if (result == null || result.isEmpty()) return null;
        if (result.getValue().compareTo(value) == 0) return result;
        return null;
    }

    
    public void inOrder(BinaryTree<E> node) {
        if (node == null || node.isEmpty()) return;
        inOrder(node.getLeft());
        System.out.print(node.getValue() + " ");
        inOrder(node.getRight());
    }

    public BinaryTree<E> getRoot() { return root; }
}
