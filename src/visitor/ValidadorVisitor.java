package visitor;

public class ValidadorVisitor implements Visitor {

    private boolean ultimoResultado;

    public boolean getUltimoResultado() {
        return ultimoResultado;
    }

    @Override
    public void visit(model.Estudiante e) {
        ultimoResultado = e.tieneDatosCompletos();
    }

    @Override
    public void visit(model.Docente p) {
        if (!p.tieneDatosCompletos()) {
            ultimoResultado = false;
            return;
        }
        
        // Regla extra del Docente
        ultimoResultado = p.getCodigo().length() <= 4;
    }

}
