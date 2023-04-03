package ContextController;

import Model.Certificado;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import View.FrmAdministrador;

public class ContextoEditarCertificaciones {

    public Certificado modCt;
    public ConsultasCertificado modCCt;
    public IFrmEditarCertificado frm;
    public FrmAdministrador frame;
    public String texto = null;
    public String folio = null;

    public ContextoEditarCertificaciones(String boton, Certificado modCt, FrmAdministrador frame) {
        this.modCt = modCt;
        this.modCCt = new ConsultasCertificado();
        this.frm = new IFrmEditarCertificado();
        this.frame = frame;
        texto = boton;
    }
}
