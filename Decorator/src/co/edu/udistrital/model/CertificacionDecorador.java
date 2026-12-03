package co.edu.udistrital.model;

/**
 * Decorador abstracto del patron GoF Decorator. Envuelve a un
 * {@link PerfilConductor}, delega las operaciones de nomina y centraliza el
 * control de vigencia temporal y las validaciones comunes de certificaciones.
 *
 * @author Juan David Diaz Perez
 */
public abstract class CertificacionDecorador extends PerfilConductor {

    private final PerfilConductor conductor;
    private final String codigoCertificacion;
    private boolean vigente;

    /**
     * Construye una envoltura de certificacion temporal sobre un perfil de
     * conductor existente.
     *
     * @param conductor perfil de conductor base o previamente decorado
     * @param codigoCertificacion codigo identificador de la certificacion
     * @throws NominaException si el conductor es nulo o el codigo esta vacio
     */
    protected CertificacionDecorador(
            final PerfilConductor conductor,
            final String codigoCertificacion) throws NominaException {
        if (conductor == null) {
            throw new NominaException("El perfil de conductor a decorar no puede ser nulo.");
        }
        validarTextoObligatorio(codigoCertificacion, "codigo de certificacion");
        this.conductor = conductor;
        this.codigoCertificacion = codigoCertificacion.trim();
        this.vigente = true;
    }

    /**
     * Marca esta certificacion temporal como vencida para impedir futuras
     * liquidaciones con ella.
     */
    public void vencerCertificacion() {
        this.vigente = false;
    }

    /**
     * Devuelve el codigo identificador de la certificacion.
     *
     * @return codigo de certificacion normalizado
     */
    protected String obtenerCodigoCertificacion() {
        return codigoCertificacion;
    }

    /**
     * Verifica que la certificacion continue vigente antes de liquidar.
     *
     * @throws NominaException si la certificacion fue marcada como vencida
     */
    protected void verificarVigencia() throws NominaException {
        if (!vigente) {
            throw new NominaException(
                    "La certificacion temporal "
                    + codigoCertificacion
                    + " esta vencida y no puede liquidarse.");
        }
    }

    /**
     * Valida que una cadena obligatoria no sea nula ni vacia.
     *
     * @param valor cadena a evaluar
     * @param campo nombre descriptivo del campo para el mensaje de error
     * @throws NominaException si la cadena es nula o contiene solo espacios
     */
    protected final void validarTextoObligatorio(
            final String valor,
            final String campo) throws NominaException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new NominaException("El campo " + campo + " no puede estar vacio.");
        }
    }

    /**
     * Valida que un monto o factor numerico sea estrictamente positivo.
     *
     * @param valor numero a evaluar
     * @param campo nombre descriptivo del campo para el mensaje de error
     * @throws NominaException si el valor es menor o igual que cero
     */
    protected final void validarMontoPositivo(
            final double valor,
            final String campo) throws NominaException {
        if (valor <= 0.0) {
            throw new NominaException("El campo " + campo + " debe ser mayor que cero.");
        }
    }

    @Override
    public double calcularSalario() throws NominaException {
        verificarVigencia();
        return conductor.calcularSalario();
    }

    @Override
    public void obtenerResumenPerfil() throws NominaException {
        verificarVigencia();
    }
}
