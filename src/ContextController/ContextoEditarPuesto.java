//Contexto de las clases que se instancian para el controlado la ventana EditarPuesto
package ContextController;

import Querys.ConsultasPuesto;
import Model.Puesto;
import Subviews.IFrmEditarPuesto;
import View.IFrmAreasPuestos;

public class ContextoEditarPuesto {

    public Puesto modeloPuesto;
    public ConsultasPuesto consultasPuesto;
    public IFrmEditarPuesto ventanaEditarPuesto;
    public IFrmAreasPuestos ventanaAreaPuesto;
    public String texto = null;
    public int folio;

    public ContextoEditarPuesto(String textoBotón, int folioTrabajador, IFrmAreasPuestos frm) {
        this.modeloPuesto = new Puesto();
        this.consultasPuesto = new ConsultasPuesto();
        this.ventanaEditarPuesto = new IFrmEditarPuesto();
        this.ventanaAreaPuesto = frm;
        this.texto = textoBotón;
        this.folio = folioTrabajador;
    }
}
