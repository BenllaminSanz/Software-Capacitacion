package ContextController;

import Model.HistorialCurso;
import Querys.ConsultasHistorialCurso;
import Subviews.IFrmEditarHistorialCurso;
import View.IFrmCapacitaciones;

public class ContextoEditarHistorialCurso {

    public HistorialCurso modeloHistoria;
    public ConsultasHistorialCurso consultasHistorialCurso;
    public IFrmEditarHistorialCurso ventanaEditarHistorialCurso;
    public IFrmCapacitaciones frame;
    public String curso;
    public String folio;
    public String texto;

    public ContextoEditarHistorialCurso(String curso, String folio, String texto, IFrmCapacitaciones frm) {
        this.modeloHistoria = new HistorialCurso();
        this.consultasHistorialCurso = new ConsultasHistorialCurso();
        this.ventanaEditarHistorialCurso = new IFrmEditarHistorialCurso();
        this.frame = frm;
        this.curso = curso;
        this.folio = folio;
        this.texto = texto;
    }
}
