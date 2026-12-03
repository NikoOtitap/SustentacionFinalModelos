package co.edu.udistrital.model;

import java.util.Locale;

/**
 * ComponenteConcreto del patron GoF Decorator. Representa a un conductor base
 * del sistema de transporte con su nombre, licencia y salario base mensual.
 *
 * @author Juan David Diaz Perez
 */
public class ConductorBase extends PerfilConductor {

    private final String nombre;
    private final String licencia;
    private final double salarioBase;
    

    /**
     * Construye un perfil de conductor base validando sus datos esenciales.
     *
     * @param nombre nombre completo del conductor
     * @param licencia categoria o identificador de licencia vigente
     * @param salarioBase salario base positivo asignado al conductor
     * @throws NominaException si el nombre o licencia estan vacios o el salario
     * no es positivo
     */
    public ConductorBase(
            final String nombre,
            final String licencia,
            final double salarioBase) throws NominaException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new NominaException("El nombre del conductor no puede estar vacio.");
        }
        if (licencia == null || licencia.trim().isEmpty()) {
            throw new NominaException("La licencia del conductor no puede estar vacia.");
        }
        if (salarioBase <= 0.0) {
            throw new NominaException("El salario base debe ser mayor que cero.");
        }
        super.nominafinal = super.getNominafinal();
        this.nombre = nombre.trim();
        this.licencia = licencia.trim();
        this.salarioBase = salarioBase;
    }

    @Override
    public double calcularSalario() {
        return salarioBase;
    }

    @Override
    public void obtenerResumenPerfil() {
        super.nominafinal.setLicenciaVehiculo(licencia);
        super.nominafinal.setNombreConductor(nombre);
        super.nominafinal.setSalarioBase(salarioBase);
    }
}
