package ContextController;

import Model.RequerimientosCurso;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmEditarDocumento;
import View.IFrmCapacitaciones;

public class ContextoEditarDocumento {

    public RequerimientosCurso modeloRequerimientos;
    public ConsultasRequerimientosCurso consultasRequerimientos;
    public IFrmEditarDocumento ventanaEditarDocumento;
    public IFrmCapacitaciones ventanaCapacitaciones;
    public String boton;
    public String folio;

    public ContextoEditarDocumento(String txtBoton, String idCurso, IFrmCapacitaciones frm) {
        this.modeloRequerimientos = new RequerimientosCurso();
        this.consultasRequerimientos = new ConsultasRequerimientosCurso();
        this.ventanaEditarDocumento = new IFrmEditarDocumento();
        this.ventanaCapacitaciones = frm;
        this.boton = txtBoton;
        this.folio = idCurso;
    }
}
