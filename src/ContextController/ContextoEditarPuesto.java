//Contexto de las clases que se instancian para el controlado la ventana EditarPuesto
package ContextController;

import Querys.ConsultasPuesto;
import Model.Puesto;
import Subviews.IFrmEditarPuesto;

public class ContextoEditarPuesto {

    public Puesto modeloPuesto;
    public ConsultasPuesto consultasPuesto;
    public IFrmEditarPuesto ventanaEditarPuesto;
    public String texto = null;
    public int folio;

    public ContextoEditarPuesto(String textoBotón, int folioTrabajador) {
        modeloPuesto = new Puesto();
        consultasPuesto = new ConsultasPuesto();
        ventanaEditarPuesto = new IFrmEditarPuesto();
        texto = textoBotón;
        folio = folioTrabajador;
    }
}
