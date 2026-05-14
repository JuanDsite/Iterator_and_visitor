package model;

public class Docente extends Persona {

    public Docente(String codigo, String nombres, String direccion) {
        super(nombres, codigo, direccion);
    }

    @Override
    public void accept(visitor.Visitor v) {
        v.visit(this);
    }

    @Override
    public String toString() {
        return "[Docente]    " + nombres + " - Cód: " + codigo;
    }

}
