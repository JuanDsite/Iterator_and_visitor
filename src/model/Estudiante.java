package model;

import visitor.Visitor;

public class Estudiante extends Persona {

    public Estudiante(String codigo, String nombres, String direccion) {
        super(nombres, codigo, direccion);
    }

    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }


    @Override
    public String toString() {
        return "[Estudiante] " + nombres + " - Cód: " + codigo;
    }


}
