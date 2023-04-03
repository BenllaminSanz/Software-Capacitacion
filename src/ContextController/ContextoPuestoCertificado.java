package ContextController;

import Model.Certificado;
import Model.Puesto;
import Querys.ConsultasCertificado;
import Subviews.IFrmEditarCertificado;
import Subviews.IFrmPuestoCertificado;

public class ContextoPuestoCertificado {
    public Puesto mod;
    public Certificado modC;
    public ConsultasCertificado modCC;
    public IFrmEditarCertificado frmE;
    public IFrmPuestoCertificado frm;
    
    public ContextoPuestoCertificado(Certificado cer, IFrmEditarCertificado frmEC){
        mod = new Puesto();
        modC = cer;
        modCC = new ConsultasCertificado();
        frmE = frmEC;
        frm = new IFrmPuestoCertificado();
    }
}
