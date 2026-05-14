package main;

import collection.GrupoPersonas;
import iterator.Iterator;
import model.Docente;
import model.Estudiante;
import visitor.NotificadorVisitor;

public class App {

    public static void main(String[] args) {

        // ── 1. Crear personas ────────────────────────────────────────
        Estudiante ana   = new Estudiante("1001", "Ana Torres",   "Calle 10 #5-20");
        Estudiante pedro = new Estudiante("1002", "Pedro Gómez",  "Carrera 7 #3-15");
        Estudiante luis  = new Estudiante("1003", "Luis Ramírez", ""); // sin dirección

        Docente marta  = new Docente("201",   "Marta Díaz",   "Av. 68 #10-30");
        Docente carlos = new Docente("99999", "Carlos Ruiz",  "Calle 5 #1-10"); // código > 4 dígitos
        Docente sofia  = new Docente("301",   "Sofía Vargas", "Cra. 15 #22-40");

        // ── 2. Agregar teléfonos ─────────────────────────────────────
        ana.agregarTelefono("3001234567");
        pedro.agregarTelefono("3109876543");
        // luis sin teléfono → datos incompletos

        marta.agregarTelefono("3201112233");
        carlos.agregarTelefono("3154445566");
        sofia.agregarTelefono("3007778899");

        // ── 3. Poblar la colección ───────────────────────────────────
        GrupoPersonas grupo = new GrupoPersonas();
        grupo.agregar(ana);
        grupo.agregar(pedro);
        grupo.agregar(luis);
        grupo.agregar(marta);
        grupo.agregar(carlos);
        grupo.agregar(sofia);

        // ── 4. Recorrido 1: TreeSet (orden alfabético) ───────────────
        System.out.println("════════════════════════════════════════");
        System.out.println(" RECORRIDO 1 — TreeSet (alfabético)");
        System.out.println("════════════════════════════════════════");

        Iterator<model.Persona> iterTree = grupo.createIterator();
        while (iterTree.hasNext()) {
            System.out.println(iterTree.next());
        }

        // ── 5. Recorrido 2: ArrayList (orden inserción) ──────────────
        System.out.println("\n════════════════════════════════════════");
        System.out.println(" RECORRIDO 2 — ArrayList (inserción)");
        System.out.println("════════════════════════════════════════");

        Iterator<model.Persona> iterList = grupo.createIteratorArrayList();
        while (iterList.hasNext()) {
            System.out.println(iterList.next());
        }

        // ── 6. Visitor: Validador + Notificador ──────────────────────
        System.out.println("\n════════════════════════════════════════");
        System.out.println(" VISITOR — Validación y notificación");
        System.out.println("════════════════════════════════════════");

        NotificadorVisitor notificador = new NotificadorVisitor();

        Iterator<model.Persona> iterVisitor = grupo.createIterator();
        while (iterVisitor.hasNext()) {
            iterVisitor.next().accept(notificador);
        }
    }
}