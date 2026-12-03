package co.edu.udistrital.model;

/**
 * Interfaz Componente del patron GoF Decorator. Define el contrato uniforme
 * para liquidar el salario y describir el perfil tanto de un conductor base
 * como de sus envolturas temporales de certificacion.
 *
 * @author Juan David Diaz Perez
 */
public abstract class PerfilConductor {

    protected NominaFinal nominafinal;

    public PerfilConductor() {
        this.nominafinal = new NominaFinal();
    }
    /**
     * Calcula el salario vigente del perfil de conductor incluyendo los bonos
     * de sus certificaciones activas.
     *
     * @return salario total calculado para el perfil
     * @throws NominaException si alguna certificacion activa se encuentra
     * vencida
     */
    public abstract double calcularSalario() throws NominaException;

    /**
     * Genera el resumen descriptivo del conductor y sus certificaciones
     * aplicadas.
     *
     * @return cadena descriptiva del perfil y sus envolturas
     * @throws NominaException si alguna certificacion activa se encuentra
     * vencida
     */
    public abstract void obtenerResumenPerfil() throws NominaException;

    public NominaFinal getNominafinal() {
        return nominafinal;
    }
}
