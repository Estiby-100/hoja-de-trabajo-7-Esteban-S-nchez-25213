// Clase: BinaryTree
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

public class BinaryTree<E> {
    protected E value;
    protected BinaryTree<E> left, right, parent;

    public BinaryTree() {
        value = null;
        left = right = parent = null;
    }

    public BinaryTree(E value) {
        this.value = value;
        left = right = parent = null;
    }

    public BinaryTree(E value, BinaryTree<E> left, BinaryTree<E> right) {
        this.value = value;
        setLeft(left);
        setRight(right);
        parent = null;
    }

    public E getValue() { return value; }
    public void setValue(E value) { this.value = value; }

    public BinaryTree<E> getLeft() { return left; }
    public BinaryTree<E> getRight() { return right; }
    public BinaryTree<E> getParent() { return parent; }

    public void setLeft(BinaryTree<E> left) {
        this.left = left;
        if (left != null) left.parent = this;
    }

    public void setRight(BinaryTree<E> right) {
        this.right = right;
        if (right != null) right.parent = this;
    }

    public boolean isEmpty() { return value == null; }
    public boolean isLeaf() { return left == null && right == null; }

    @Override
    public String toString() {
        return "[" + (left != null ? left : "") + " "
               + value + " "
               + (right != null ? right : "") + "]";
    }
}
