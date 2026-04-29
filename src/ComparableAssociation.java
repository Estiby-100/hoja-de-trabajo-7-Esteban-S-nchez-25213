// Clase: ComparableAssociation
// Estudiante: Esteban Sánchez - 25213
// Hoja de Trabajo 07 - Árboles Binarios de Búsqueda

public class ComparableAssociation<K extends Comparable<K>, V>
    extends Association<K, V>
    implements Comparable<ComparableAssociation<K, V>> {

    public ComparableAssociation(K key, V value) {
        super(key, value);
    }

    @Override
    public int compareTo(ComparableAssociation<K, V> other) {
        return this.key.compareTo(other.getKey());
    }
}