package co.edu.udistrital.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Estudiantes
 */
public class NominaFinal {

    private String nombreConductor;
    private String licenciaVehiculo;
    private double salarioBase;
    private List<NominaCertificado> listaCertificaciones;

    public NominaFinal() {
        this.listaCertificaciones = new ArrayList<>();

    }

    public NominaFinal(String nombreConductor, String licenciaVehiculo, double salarioBase) {
        this.nombreConductor = nombreConductor;
        this.licenciaVehiculo = licenciaVehiculo;
        this.salarioBase = salarioBase;
        this.listaCertificaciones = new ArrayList<>();
    }

    public void añadirCerficicacion(NominaCertificado nominaCertificado) {
        this.listaCertificaciones.add(nominaCertificado);
    }

    public String getNombreConductor() {
        return nombreConductor;
    }

    public void setNombreConductor(String nombreConductor) {
        this.nombreConductor = nombreConductor;
    }

    public String getLicenciaVehiculo() {
        return licenciaVehiculo;
    }

    public void setLicenciaVehiculo(String licenciaVehiculo) {
        this.licenciaVehiculo = licenciaVehiculo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        String infoCertificacion = "";

        if (this.listaCertificaciones != null) {
            for (NominaCertificado nomina : this.listaCertificaciones) {
                infoCertificacion += nomina.toString();
            }
        }

        return "NominaFinal{" + "nombreConductor=" + nombreConductor + ", licenciaVehiculo=" + licenciaVehiculo + ", salarioBase=" + salarioBase + infoCertificacion;
    }

}
