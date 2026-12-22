package ContextController;

import Model.RequerimientosCurso;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmAvanceAsistente;
import View.IFrmCapacitaciones;
import java.util.List;

public class ContextoEditarRequerimientos {

    public RequerimientosCursoAsistente modeloRequerimientosCurso;
    public ConsultasRequerimientosCurso consultaRequerimientosCurso;
    public IFrmAvanceAsistente ventanaEditarAvance;
    public IFrmCapacitaciones ventanaCapacitaciones;

    public ContextoEditarRequerimientos(List<RequerimientosCurso> rq, RequerimientosCursoAsistente modAc, IFrmCapacitaciones frm) {
        this.modeloRequerimientosCurso = modAc;
        this.consultaRequerimientosCurso = new ConsultasRequerimientosCurso();
        this.ventanaEditarAvance = new IFrmAvanceAsistente(rq, modAc);
        this.ventanaCapacitaciones = frm;
    }
}
