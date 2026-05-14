package iterator;

import java.util.ArrayList;
import model.Persona;

public class ArrayListIterator implements Iterator<Persona> {

    private final ArrayList<Persona> lista;
    private int index;

    public ArrayListIterator(ArrayList<Persona> lista) {
        this.lista = lista;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < lista.size();
    }

    @Override
    public Persona next() {
        return lista.get(index++);
    }

}
