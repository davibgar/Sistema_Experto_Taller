package sistemasexperto;

public class Regla {
    public final String id, diagnostico, accion;
    public final Severidad severidad;

    public Regla(String id, String diagnostico, String accion, Severidad severidad) {
        this.id = id;
        this.diagnostico = diagnostico;
        this.accion = accion;
        this.severidad = severidad;
    }
}
