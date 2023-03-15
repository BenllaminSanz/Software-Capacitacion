package ContextController;

import Model.Bajas;
import Model.ConsultasBaja;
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
