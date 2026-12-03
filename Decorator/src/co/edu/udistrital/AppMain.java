package co.edu.udistrital;

import co.edu.udistrital.model.CertificacionManejoNocturno;
import co.edu.udistrital.model.CertificacionTransportePeligroso;
import co.edu.udistrital.model.ConductorBase;
import co.edu.udistrital.model.NominaException;
import co.edu.udistrital.model.PerfilConductor;

/**
 * Punto de entrada de la aplicacion academica para demostrar el patron GoF
 * Decorator aplicado a certificaciones temporales de conductores de transporte.
 *
 * @author Juan David Diaz Perez
 */
public class AppMain {

    /**
     * Ejecuta una bateria gradual de seis casos de prueba sobre perfiles base,
     * decoraciones individuales, composicion apilada, retiro temporal de
     * envolturas y casos limite de validacion y vigencia.
     *
     * @param args argumentos de linea de comandos no utilizados
     */
    public static void main(final String[] args) {
        final Cliente cliente = new Cliente();

        try {
            cliente.enviarMensaje("--- Caso 1: Perfil base sin certificaciones ---");
            final PerfilConductor carlos = new ConductorBase("Carlos Perez", "C2", 2000000.00);
            cliente.fijarPatron(carlos);
            cliente.liquidarNomina();

            cliente.enviarMensaje("--- Caso 2: Certificacion individual sin afectar a otros ---");
            final CertificacionManejoNocturno carlosNocturno = new CertificacionManejoNocturno(
                    carlos,
                    "CERT-NOC-01",
                    "22:00-06:00",
                    300000.00);
            cliente.fijarPatron(carlosNocturno);
            cliente.liquidarNomina();

            final PerfilConductor maria = new ConductorBase("Maria Gomez", "C2", 2000000.00);
            cliente.fijarPatron(maria);
            cliente.liquidarNomina();

            cliente.enviarMensaje("--- Caso 3: Composicion apilada de certificaciones ---");
            final PerfilConductor carlosDoble = new CertificacionTransportePeligroso(
                    carlosNocturno,
                    "CERT-PEL-02",
                    "Combustibles Clase 3",
                    0.20);
            cliente.fijarPatron(carlosDoble);
            cliente.liquidarNomina();

            cliente.enviarMensaje("--- Caso 4: Retiro temporal de certificaciones ---");
            cliente.fijarPatron(carlos);
            cliente.liquidarNomina();

            cliente.enviarMensaje("--- Caso 5: Caso limite por certificacion vencida ---");
            carlosNocturno.vencerCertificacion();
            cliente.fijarPatron(carlosDoble);
            cliente.liquidarNomina();
        } catch (final NominaException excepcion) {
            cliente.enviarMensaje("Error inesperado en configuracion: " + excepcion.getMessage());
        }

        cliente.enviarMensaje("--- Caso 6: Casos limite de precondicion y validacion ---");
        cliente.fijarPatron(null);
        cliente.liquidarNomina();

        try {
            new ConductorBase("Luis Rojas", "C1", -500000.00);
        } catch (final NominaException excepcion) {
            cliente.enviarMensaje("Rechazo de construccion: " + excepcion.getMessage());
        }
    }
}
