package co.edu.udistrital.model;

import java.util.Locale;

/**
 * DecoradorConcretoA del patron GoF Decorator. Anade estado adicional de
 * certificacion temporal por manejo nocturno (franja horaria y bono fijo) al
 * perfil envuelto.
 *
 * @author Juan David Diaz Perez
 */
public class CertificacionManejoNocturno extends CertificacionDecorador {

    private final String franjaHoraria;
    private final double bonoNocturno;

    /**
     * Envuelve un perfil de conductor con la certificacion temporal de manejo
     * nocturno.
     *
     * @param conductor perfil de conductor a decorar
     * @param codigoCertificacion codigo unico de la certificacion
     * @param franjaHoraria horario autorizado para conduccion nocturna
     * @param bonoNocturno bono salarial fijo agregado al salario envuelto
     * @throws NominaException si algun parametro es invalido
     */
    public CertificacionManejoNocturno(
            final PerfilConductor conductor,
            final String codigoCertificacion,
            final String franjaHoraria,
            final double bonoNocturno) throws NominaException {
        super(conductor, codigoCertificacion);
        validarTextoObligatorio(franjaHoraria, "franja horaria");
        validarMontoPositivo(bonoNocturno, "bono nocturno");
        this.franjaHoraria = franjaHoraria.trim();
        this.bonoNocturno = bonoNocturno;
    }

    @Override
    public double calcularSalario() throws NominaException {
        return super.calcularSalario() + bonoNocturno;
    }

    @Override
    public void obtenerResumenPerfil() throws NominaException {
        super.nominafinal.añadirCerficicacion(new NominaCertificado(calcularSalario(), super.obtenerCodigoCertificacion(), franjaHoraria));
    }
}
