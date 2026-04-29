// Clase: Main
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

public class Main {
    public static void main(String[] args) {
        try {
            
            DictionaryBST dictionary = new DictionaryBST();
            dictionary.loadDictionary("diccionario.txt");

            
            System.out.println("=== Diccionario ordenado (In-order) ===");
            dictionary.printInOrder();

            
            System.out.println("\n=== Traducción de texto.txt ===");
            Translator translator = new Translator(dictionary);
            translator.translateFile("texto.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
