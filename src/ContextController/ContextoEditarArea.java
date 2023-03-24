//Contexto de las clases que se instancian para el controlado la ventana EditarArea
package ContextController;

import Model.Area;
import Querys.ConsultasArea;
import Subviews.IFrmEditarArea;

public class ContextoEditarArea {

    public Area mod;
    public ConsultasArea modC;
    public IFrmEditarArea frm;
    public String texto = null;
    public int folio;

    public ContextoEditarArea(String boton, int folioTrabajador) {
        mod = new Area();
        modC = new ConsultasArea();
        frm = new IFrmEditarArea();
        texto = boton;
        folio = folioTrabajador;
    }
}
