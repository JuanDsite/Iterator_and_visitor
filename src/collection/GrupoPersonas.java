package collection;

import iterator.ArrayListIterator;
import iterator.IterableCollection;
import iterator.Iterator;
import iterator.TreeSetIterator;
import java.util.ArrayList;
import java.util.TreeSet;
import model.Persona;

public class GrupoPersonas implements IterableCollection<Persona> {

    private final TreeSet<Persona>  conjunto; // recorrido ordenado
    private final ArrayList<Persona> lista;   // recorrido por inserción

    public GrupoPersonas() {
        this.conjunto = new TreeSet<>();
        this.lista    = new ArrayList<>();
    }

    public void agregar(Persona p) {
        conjunto.add(p);
        lista.add(p);
    }

   // Iterable solo exige uno, pero exponemos los dos

    @Override
    public Iterator<Persona> createIterator() {
        return new TreeSetIterator(conjunto);
    }

    public Iterator<Persona> createIteratorArrayList() {
        return new ArrayListIterator(lista);
    }

}
