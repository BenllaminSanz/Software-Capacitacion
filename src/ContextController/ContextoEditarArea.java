//Contexto de las clases que se instancian para el controlado la ventana EditarArea
package ContextController;

import Model.Area;
import Querys.ConsultasArea;
import Subviews.IFrmEditarArea;

public class ContextoEditarArea {

    public Area modeloArea;
    public ConsultasArea consultasArea;
    public IFrmEditarArea ventanaEditarArea;
    public String texto = null;
    public int folio;

    public ContextoEditarArea(String textoBotón, int folioTrabajador) {
        modeloArea = new Area();
        consultasArea = new ConsultasArea();
        ventanaEditarArea = new IFrmEditarArea();
        texto = textoBotón;
        folio = folioTrabajador;
    }
}
