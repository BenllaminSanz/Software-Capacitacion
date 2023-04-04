//Contexto de las clases que se instancian para el controlado la ventana Editar Bajas
package ContextController;

import Model.Bajas;
import Querys.ConsultasBaja;
import Subviews.IFrmEditarBaja;

public class ContextoEditarBaja {

    public Bajas modeloBaja;
    public ConsultasBaja consultasBaja;
    public IFrmEditarBaja ventanaEditarBaja;
    public String folio = null;
    
    public ContextoEditarBaja(String folio){
        this.modeloBaja = new Bajas();
        this.consultasBaja = new ConsultasBaja();
        this.ventanaEditarBaja = new IFrmEditarBaja();
        this.folio = folio;
    }
}
