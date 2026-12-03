package co.edu.udistrital.model;

import java.util.Locale;

/**
 * DecoradorConcretoB del patron GoF Decorator. Anade comportamiento adicional
 * de calculo porcentual de bono por riesgo y generacion de protocolo de
 * seguridad HAZMAT sobre el salario del perfil envuelto.
 *
 * @author Juan David Diaz Perez
 */
public class CertificacionTransportePeligroso extends CertificacionDecorador {

    private final String tipoCarga;
    private final double porcentajeRiesgo;

    /**
     * Envuelve un perfil de conductor con la certificacion temporal para
     * transporte de mercancias peligrosas.
     *
     * @param conductor perfil de conductor a decorar
     * @param codigoCertificacion codigo unico de la certificacion
     * @param tipoCarga clasificacion de la carga peligrosa autorizada
     * @param porcentajeRiesgo fraccion decimal positiva hasta 1.0 (ej. 0.20)
     * @throws NominaException si algun parametro es invalido o supera 1.0
     */
    public CertificacionTransportePeligroso(
            final PerfilConductor conductor,
            final String codigoCertificacion,
            final String tipoCarga,
            final double porcentajeRiesgo) throws NominaException {
        super(conductor, codigoCertificacion);
        validarTextoObligatorio(tipoCarga, "tipo de carga");
        validarMontoPositivo(porcentajeRiesgo, "porcentaje de riesgo");
        if (porcentajeRiesgo > 1.0) {
            throw new NominaException("El porcentaje de riesgo no puede superar 1.0 (100%).");
        }
        this.tipoCarga = tipoCarga.trim();
        this.porcentajeRiesgo = porcentajeRiesgo;
    }

    private double calcularBonoRiesgo(final double salarioPrevio) {
        return salarioPrevio * porcentajeRiesgo;
    }

    private String generarProtocoloSeguridad() {
        return "Protocolo HAZMAT activo para " + tipoCarga;
    }

    @Override
    public double calcularSalario() throws NominaException {
        final double salarioPrevio = super.calcularSalario();
        return salarioPrevio + calcularBonoRiesgo(salarioPrevio);
    }

    @Override
    public void obtenerResumenPerfil() throws NominaException {
        super.nominafinal.añadirCerficicacion(new NominaCertificado(calcularSalario(),super.obtenerCodigoCertificacion(), generarProtocoloSeguridad()));
    }
}
