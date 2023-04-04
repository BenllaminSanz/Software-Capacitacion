package ContextController;

import Model.Certificado;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import View.FrmAdministrador;

public class ContextoEditarCertificaciones {

    public Certificado modeloCertificado;
    public ConsultasCertificado consultasCertificado;
    public IFrmEditarCertificado ventanaEditarCertificado;
    public FrmAdministrador ventanaAdministrador;
    public String texto = null;
    public String folio = null;

    public ContextoEditarCertificaciones(String textoBotón, Certificado modCertificado, FrmAdministrador frmAdministrador ){
        this.modeloCertificado = modCertificado;
        this.consultasCertificado = new ConsultasCertificado();
        this.ventanaEditarCertificado = new IFrmEditarCertificado();
        this.ventanaAdministrador = frmAdministrador;
        texto = textoBotón;
    }
}
