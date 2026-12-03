package co.edu.udistrital;

import co.edu.udistrital.model.NominaException;
import co.edu.udistrital.model.NominaFinal;
import co.edu.udistrital.model.PerfilConductor;
import co.edu.udistrital.view.MostrarConsola;
import java.util.Locale;

/**
 * Cliente del patron GoF Decorator. Invoca la liquidacion de nomina sobre un
 * {@link PerfilConductor} sin conocer si trata con un conductor base o con
 * multiples certificaciones envolventes, reportando los resultados mediante
 * {@link MostrarConsola}.
 *
 * @author Juan David Diaz Perez
 */
public class Cliente {

    private final MostrarConsola salida;
    private PerfilConductor patron;

    /**
     * Construye el cliente inicializando su vista de salida por consola.
     */
    public Cliente() {
        this.salida = new MostrarConsola();
    }

    /**
     * Configura el componente o cadena decorada de conductor que liquidara el
     * cliente.
     *
     * @param patron perfil de conductor base o decorado
     */
    public void fijarPatron(final PerfilConductor patron) {
        this.patron = patron;
    }

    /**
     * Delega en la vista la impresion de un mensaje informativo.
     *
     * @param mensaje texto a mostrar en consola
     */
    public void enviarMensaje(final String mensaje) {
        salida.mostrarInformacion(mensaje);
    }

    /**
     * Solicita al perfil configurado su resumen y el calculo de salario,
     * reportando la liquidacion o cualquier rechazo controlado del modelo.
     */
    public void liquidarNomina() {
        if (patron == null) {
            enviarMensaje("Error: No se ha configurado un perfil de conductor para liquidar.");
            return;
        }
        try {
            patron.obtenerResumenPerfil();
            final NominaFinal nomina = patron.getNominafinal();
            final double salarioTotal = patron.calcularSalario();
            enviarMensaje(nomina.toString() + "Con salario total: " + salarioTotal);
        } catch (final NominaException excepcion) {
            enviarMensaje("Rechazo de nomina: " + excepcion.getMessage());
        }
    }
}
