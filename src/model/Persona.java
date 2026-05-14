package model;

import java.util.ArrayList;
import visitor.Visitable;

public abstract class Persona implements Visitable,Comparable<Persona> {

    protected String nombres;
    protected String codigo;
    protected String direccion;
    protected ArrayList<String> telefonos;

    public Persona(String nombres, String codigo, String direccion) {
        this.nombres = nombres;
        this.codigo = codigo;
        this.direccion = direccion;
        this.telefonos = new ArrayList<>();
    }


    public void agregarTelefono(String telefono) {
        this.telefonos.add(telefono);
    }


    public boolean tieneDatosCompletos() {
        return codigo    != null && !codigo.isBlank()
            && nombres   != null && !nombres.isBlank()
            && direccion != null && !direccion.isBlank()
            && !telefonos.isEmpty();
    }

    // Para que TreeSet pueda ordenar automáticamente
    @Override
    public int compareTo(Persona o) {
        int cmp = this.nombres.compareToIgnoreCase(o.nombres);
        if (cmp != 0) return cmp;
        // desempate por clase para que TreeSet no descarte duplicados de nombre
        return this.getClass().getSimpleName().compareTo(o.getClass().getSimpleName());
    }

    // Aquí entra el patrón Visitor — cada subclase lo implementa
    @Override
    public abstract void accept(visitor.Visitor v);

    

    // Getters
    public String getCodigo()              { return codigo; }
    public String getNombres()             { return nombres; }
    public String getDireccion()           { return direccion; }
    public ArrayList<String> getTelefonos(){ return telefonos; }


}
