// Clase: Translator
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

import java.io.*;

public class Translator {

    private DictionaryBST dictionary;

    public Translator(DictionaryBST dictionary) {
        this.dictionary = dictionary;
    }

    
    public void translateFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            translateLine(line);
        }
        reader.close();
    }

    private void translateLine(String line) {
        String[] words = line.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            
            String punctuation = "";
            if (!word.isEmpty()) {
                char last = word.charAt(word.length() - 1);
                if (last == '.' || last == ',' ||
                    last == '!' || last == '?') {
                    punctuation = String.valueOf(last);
                    word = word.substring(0, word.length() - 1);
                }
            }

            String translation = dictionary.translate(word.toLowerCase());

            if (translation != null) {
                result.append(translation);
            } else {
                result.append("*").append(word).append("*");
            }

            result.append(punctuation);
            if (i < words.length - 1) result.append(" ");
        }

        System.out.println(result.toString());
    }
}
