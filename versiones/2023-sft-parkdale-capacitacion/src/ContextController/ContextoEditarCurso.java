package ContextController;

import Model.Curso;
import Querys.ConsultasCurso;
import Subviews.IFrmEditarCurso;
import View.IFrmCapacitaciones;

public class ContextoEditarCurso {

    public Curso modeloCurso;
    public ConsultasCurso consutasCurso;
    public IFrmEditarCurso ventanaEditarCurso;
    public IFrmCapacitaciones ventanaCertficados;
    public String texto;
    public String folio;

    public ContextoEditarCurso(String texto, String folioTrabajador, IFrmCapacitaciones frmA) {
        this.modeloCurso = new Curso();
        this.consutasCurso = new ConsultasCurso();
        this.ventanaEditarCurso = new IFrmEditarCurso();
        this.ventanaCertficados = frmA;
        this.texto = texto;
        this.folio = folioTrabajador;
    }
}
