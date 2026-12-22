package ContextController;

import Model.AsistenteCurso;
import Model.Curso;
import Model.HistorialCurso;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasAsistentesCurso;
import Querys.ConsultasCurso;
import Querys.ConsultasHistorialCurso;
import Querys.ConsultasRequerimientosCurso;
import View.FrmAdministrador;
import View.IFrmCapacitaciones;

public class ContextoCapacitacionesCertificaciones {

    public Curso modeloCurso;
    public ConsultasCurso consultasCurso;
    public HistorialCurso modeloHistorial;
    public ConsultasHistorialCurso consultasHistorial;
    public AsistenteCurso modeloAsistentes;
    public ConsultasAsistentesCurso consultasAsistente;
    public RequerimientosCursoAsistente modeloRequerimientosAsistente;
    public ConsultasRequerimientosCurso consultasRequerimientosCurso;
    public IFrmCapacitaciones ventanaCapacitacion;
    public FrmAdministrador ventanaAdministrador;

    public ContextoCapacitacionesCertificaciones(FrmAdministrador frame) {
        this.modeloCurso = new Curso();
        this.consultasCurso = new ConsultasCurso();
        this.modeloHistorial = new HistorialCurso();
        this.consultasHistorial = new ConsultasHistorialCurso();
        this.modeloAsistentes =  new AsistenteCurso();
        this.consultasAsistente = new ConsultasAsistentesCurso();
        this.modeloRequerimientosAsistente = new RequerimientosCursoAsistente();
        this.consultasRequerimientosCurso = new ConsultasRequerimientosCurso();
        this.ventanaCapacitacion =  new IFrmCapacitaciones();
        this.ventanaAdministrador = frame;
    }
}
