package co.edu.udistrital.model;

/**
 * Excepcion controlada que representa un rechazo o error de validacion en el
 * calculo y liquidacion de la nomina de un perfil de conductor.
 *
 * @author Juan David Diaz Perez
 */
public class NominaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepcion con el mensaje descriptivo del rechazo.
     *
     * @param mensaje detalle del incumplimiento detectado en la nomina
     */
    public NominaException(final String mensaje) {
        super(mensaje);
    }
}
