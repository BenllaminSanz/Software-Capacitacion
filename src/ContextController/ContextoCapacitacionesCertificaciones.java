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

    public Trabajador modeloTrabajador;
    public ConsultasTrabajador consultasTrabajador;
    public Capacitacion modeloCapacitacion;
    public ConsultasCapacitacion consultasCapacitacion;
    public Certificado modeloCartificado;
    public ConsultasCertificado consultasCertificado;
    public IFrmCapacitaciones ventanaCapacitacion;
    public FrmAdministrador ventanaAdministrador;

    public ContextoCapacitacionesCertificaciones(FrmAdministrador frmAdministrador) {
        this.modeloTrabajador = new Trabajador();
        this.consultasTrabajador = new ConsultasTrabajador();
        this.modeloCapacitacion = new Capacitacion();
        this.consultasCapacitacion = new ConsultasCapacitacion();
        this.modeloCartificado = new Certificado();
        this.consultasCertificado = new ConsultasCertificado();
        ventanaCapacitacion = new IFrmCapacitaciones();
        ventanaAdministrador = frmAdministrador;
    }
}
