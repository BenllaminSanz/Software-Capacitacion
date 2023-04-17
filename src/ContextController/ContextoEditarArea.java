//Contexto de las clases que se instancian para el controlado la ventana EditarArea
package ContextController;

import Model.Area;
import Querys.ConsultasArea;
import Subviews.IFrmEditarArea;
import View.IFrmAreasPuestos;

public class ContextoEditarArea {

    public Area modeloArea;
    public ConsultasArea consultasArea;
    public IFrmEditarArea ventanaEditarArea;
    public IFrmAreasPuestos ventanaAreasPuestos;
    public String texto = null;
    public int folio;

    public ContextoEditarArea(String textoBotón, int folioTrabajador, IFrmAreasPuestos frm) {
        this.modeloArea = new Area();
        this.consultasArea = new ConsultasArea();
        this.ventanaEditarArea = new IFrmEditarArea();
        this.ventanaAreasPuestos = frm;
        this.texto = textoBotón;
        this.folio = folioTrabajador;
    }
}
