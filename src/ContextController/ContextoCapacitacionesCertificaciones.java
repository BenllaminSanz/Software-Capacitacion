package ContextController;

import Model.Curso;
import Model.HistorialCurso;
import Querys.ConsultasCurso;
import Querys.ConsultasHistorialCurso;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;

public class ContextoCapacitacionesCertificaciones {

    public Curso modeloCurso;
    public ConsultasCurso consultasCurso;
    public HistorialCurso modeloHistorial;
    public ConsultasHistorialCurso consultasHistorial;
    public IFrmCapacitaciones ventanaCapacitacion;
    public FrmAdministrador ventanaAdministrador;

    public ContextoCapacitacionesCertificaciones(FrmAdministrador frame) {
        this.modeloCurso = new Curso();
        this.consultasCurso = new ConsultasCurso();
        this.modeloHistorial = new HistorialCurso();
        this.consultasHistorial = new ConsultasHistorialCurso();
        this.ventanaCapacitacion =  new IFrmCapacitaciones();
        this.ventanaAdministrador = frame;
    }
}
