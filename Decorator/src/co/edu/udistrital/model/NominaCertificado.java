package co.edu.udistrital.model;

/**
 *
 * @author Estudiantes
 */
public class NominaCertificado {

    private double bonusSalario;
    private String codigoCertificacion;
    private String descripcionNomina;

    public NominaCertificado(double bonusSalario, String codigoCertificacion, String descripcionNomina) {
        this.bonusSalario = bonusSalario;
        this.codigoCertificacion = codigoCertificacion;
        this.descripcionNomina = descripcionNomina;
    }
    
    

    public double getBonusSalario() {
        return bonusSalario;
    }

    public void setBonusSalario(double bonusSalario) {
        this.bonusSalario = bonusSalario;
    }

    public String getCodigoCertificacion() {
        return codigoCertificacion;
    }

    public void setCodigoCertificacion(String codigoCertificacion) {
        this.codigoCertificacion = codigoCertificacion;
    }

    public String getDescripcionNomina() {
        return descripcionNomina;
    }

    public void setDescripcionNomina(String descripcionNomina) {
        this.descripcionNomina = descripcionNomina;
    }

    @Override
    public String toString() {
        return "NominaCertificado{" + "bonusSalario=" + bonusSalario + ", codigoCertificacion=" + codigoCertificacion + ", descripcionNomina=" + descripcionNomina + '}';
    }

    
}
