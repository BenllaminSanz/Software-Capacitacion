//Contexto de las clases que se instancian para el controlado la ventana EditarPuesto
package ContextController;

import Querys.ConsultasPuesto;
import Model.Puesto;
import Subviews.IFrmEditarPuesto;

public class ContextoEditarPuesto {

    public Puesto mod;
    public ConsultasPuesto modC;
    public IFrmEditarPuesto frm;
    public String texto = null;
    public int folio;

    public ContextoEditarPuesto(String boton, int folioTrabajador) {
        mod = new Puesto();
        modC = new ConsultasPuesto();
        frm = new IFrmEditarPuesto();
        texto = boton;
        folio = folioTrabajador;
    }
}
