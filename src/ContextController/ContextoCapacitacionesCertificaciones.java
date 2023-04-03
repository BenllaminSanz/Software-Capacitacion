//Contexto de las clases que se instancian para el controlado la ventana Capacitaciones
package ContextController;

import Model.Capacitacion;
import Model.Certificado;
import Model.Trabajador;
import Querys.ConsultasCapacitacion;
import Querys.ConsultasCertificado;
import Querys.ConsultasTrabajador;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;

public class ContextoCapacitacionesCertificaciones {

    public Trabajador modT;
    public ConsultasTrabajador modTC;
    public Capacitacion modC;
    public ConsultasCapacitacion modCC;
    public Certificado modCt;
    public ConsultasCertificado modCCt;
    public IFrmCapacitaciones frmL;
    public FrmAdministrador frame;

    public ContextoCapacitacionesCertificaciones(FrmAdministrador frm) {
        this.modT = new Trabajador();
        this.modTC = new ConsultasTrabajador();
        this.modC = new Capacitacion();
        this.modCC = new ConsultasCapacitacion();
        this.modCt = new Certificado();
        this.modCCt = new ConsultasCertificado();
        frmL = new IFrmCapacitaciones();
        frame = frm;
    }
}
