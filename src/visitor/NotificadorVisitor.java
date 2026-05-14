package visitor;

public class NotificadorVisitor implements Visitor {

    private final ValidadorVisitor validador = new ValidadorVisitor();

    @Override
    public void visit(model.Estudiante e) {
        e.accept(validador);
        if (!validador.getUltimoResultado()) {
            System.out.println("NOTIFICACION -> Estudiante '"
                + e.getNombres() + "': datos incompletos.");
        } else {
            System.out.println("OK -> Estudiante '"
                    + e.getNombres() + "': datos completos.");
        }
    }

    @Override
    public void visit(model.Docente p) {
        p.accept(validador);
        if (!validador.getUltimoResultado()) {
            if (!p.tieneDatosCompletos()) {
                System.out.println("NOTIFICACION -> Docente '"
                        + p.getNombres() + "': datos incompletos.");
            } else {
                System.out.println("NOTIFICACION -> Docente '"
                        + p.getNombres() + "': código supera 4 dígitos.");
            }
        } else {
            System.out.println("OK -> Docente '"
                    + p.getNombres() + "': datos completos y código válido.");
        }
    }

}
