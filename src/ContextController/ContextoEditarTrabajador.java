//Contexto de las clases que se instancian para el controlado la ventana EditarTrabajador
package ContextController;

import Querys.ConsultasTrabajador;
import Model.Trabajador;
import Subviews.IFrmEditarTrabajador;

public class ContextoEditarTrabajador {

    public Trabajador mod;
    public ConsultasTrabajador modC;
    public IFrmEditarTrabajador frm;
    public String texto = null;
    public String folio = null;

    public ContextoEditarTrabajador(String boton, String folioTrabajador) {
        mod = new Trabajador();
        modC = new ConsultasTrabajador();
        frm = new IFrmEditarTrabajador();
        texto = boton;
        folio = folioTrabajador;
    }

}
