// Clase: DictionaryBST
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

import java.io.*;

public class DictionaryBST extends BST<ComparableAssociation<String, String>> {

    public DictionaryBST() {
        super();
    }

    // Precondición: filename es un archivo válido con formato (english, spanish)
    // Postcondición: todas las asociaciones del archivo insertadas en el BST
    public void loadDictionary(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            line = line.replace("(", "").replace(")", "");
            String[] parts = line.split(",", 2);

            if (parts.length == 2) {
                String english = parts[0].trim().toLowerCase();
                String spanish = parts[1].trim();
                insert(new ComparableAssociation<>(english, spanish));
            }
        }
        reader.close();
    }

    // Precondición: word no es null
    // Postcondición: retorna traducción en español o null si no existe
    public String translate(String word) {
        ComparableAssociation<String, String> key =
            new ComparableAssociation<>(word.toLowerCase(), null);
        BinaryTree<ComparableAssociation<String, String>> result = search(key);
        if (result != null) return result.getValue().getValue();
        return null;
    }

    // Postcondición: imprime todas las asociaciones ordenadas por inglés
    public void printInOrder() {
        printInOrder(root);
        System.out.println();
    }

    private void printInOrder(
        BinaryTree<ComparableAssociation<String, String>> node) {
        if (node == null || node.isEmpty()) return;
        printInOrder(node.getLeft());
        System.out.print(node.getValue() + " ");
        printInOrder(node.getRight());
    }
}
