package ContextController;

import Model.RequerimientosCurso;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmEditarRequerimiento;
import View.IFrmCapacitaciones;

public class ContextoEditarDocumento {

    public RequerimientosCurso modeloRequerimientos;
    public ConsultasRequerimientosCurso consultasRequerimientos;
    public IFrmEditarRequerimiento ventanaEditarDocumento;
    public IFrmCapacitaciones ventanaCapacitaciones;
    public String curso;
    public String boton;
    public String folio;

    public ContextoEditarDocumento(String curso, String txtBoton, String folio, IFrmCapacitaciones frm) {
        this.modeloRequerimientos = new RequerimientosCurso();
        this.consultasRequerimientos = new ConsultasRequerimientosCurso();
        this.ventanaEditarDocumento = new IFrmEditarRequerimiento();
        this.ventanaCapacitaciones = frm;
        this.curso = curso;
        this.boton = txtBoton;
        this.folio = folio;
    }
}
