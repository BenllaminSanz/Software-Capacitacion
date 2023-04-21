package Controller;

import ContextController.ContextoEditarRequerimientos;
import Model.RequerimientosCursoAsistente;
import Querys.ConsultasRequerimientosCurso;
import Subviews.IFrmAvanceAsistente;
import View.IFrmCapacitaciones;

public class CtrlEditarRequerimientos {

    private final RequerimientosCursoAsistente mod;
    private final ConsultasRequerimientosCurso modC;
    private final IFrmAvanceAsistente frm;
    private final IFrmCapacitaciones frmA;
    
    
    CtrlEditarRequerimientos(ContextoEditarRequerimientos contexto) {
        this.mod = contexto.modeloRequerimientosCurso;
        this.modC = contexto.consultaRequerimientosCurso;
        this.frm = contexto.ventanaEditarAvance;
        this.frmA = contexto.ventanaCapacitaciones;
    }

    void iniciar() {
        
    }
}
