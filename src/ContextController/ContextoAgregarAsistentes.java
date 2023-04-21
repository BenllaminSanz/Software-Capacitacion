package ContextController;

import Model.AsistenteCurso;
import Querys.ConsultasAsistentesCurso;
import Subviews.IFrmAsistenteCurso;
import View.IFrmCapacitaciones;

public class ContextoAgregarAsistentes {

    public AsistenteCurso modeloAsistenteCurso;
    public ConsultasAsistentesCurso consutlasAsistentes;
    public IFrmAsistenteCurso ventanaAgregarAsistente;
    public IFrmCapacitaciones ventanaCapacitaciones;
    public String idCurso;
    public String idHistorial;

    public ContextoAgregarAsistentes(String IDCurso, String IDHistorial, IFrmCapacitaciones frm) {
        this.modeloAsistenteCurso = new AsistenteCurso();
        this.consutlasAsistentes = new ConsultasAsistentesCurso();
        this.ventanaAgregarAsistente = new IFrmAsistenteCurso();
        this.ventanaCapacitaciones = frm;
        this.idCurso = IDCurso;
        this.idHistorial = IDHistorial;
    }
}
