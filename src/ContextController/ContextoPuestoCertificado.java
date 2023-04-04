package ContextController;

import Model.Certificado;
import Model.Puesto;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import Subviews.IFrmPuestoCertificado;

public class ContextoPuestoCertificado {

    public Puesto modeloPuesto;
    public Certificado modeloCertificado;
    public ConsultasCertificado consultasCertificado;
    public IFrmEditarCertificado ventanaEditarCertificado;
    public IFrmPuestoCertificado ventanaAdministrador;

    public ContextoPuestoCertificado(Certificado modCertificado, IFrmEditarCertificado frmEditarCertificado) {
        modeloPuesto = new Puesto();
        modeloCertificado = modCertificado;
        consultasCertificado = new ConsultasCertificado();
        ventanaEditarCertificado = frmEditarCertificado;
        ventanaAdministrador = new IFrmPuestoCertificado();
    }
}
