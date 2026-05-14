package iterator;

import java.util.TreeSet;
import model.Persona;

public class TreeSetIterator implements Iterator<Persona> {

    private final java.util.Iterator<Persona> iter;

    public TreeSetIterator(TreeSet<Persona> conjunto) {
        this.iter = conjunto.iterator();
    }

    @Override
    public boolean hasNext() {
        return iter.hasNext();
    }

    @Override
    public Persona next() {
        return iter.next();
    }

}