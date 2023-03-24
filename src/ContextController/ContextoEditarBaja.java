//Contexto de las clases que se instancian para el controlado la ventana Editar Bajas
package ContextController;

import Model.Bajas;
import Querys.ConsultasBaja;
import Subviews.IFrmEditarBaja;

public class ContextoEditarBaja {

    public Bajas mod;
    public ConsultasBaja modC;
    public IFrmEditarBaja frm;
    public String folio = null;
    
    public ContextoEditarBaja(String folio){
        this.mod = new Bajas();
        this.modC = new ConsultasBaja();
        this.frm = new IFrmEditarBaja();
        this.folio = folio;
        mod.setFolio_Trabajador(folio);
    }
}
