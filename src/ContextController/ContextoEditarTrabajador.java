//Contexto de las clases que se instancian para el controlado la ventana EditarTrabajador
package ContextController;

import Querys.ConsultasTrabajador;
import Model.Trabajador;
import Subviews.IFrmEditarTrabajador;

public class ContextoEditarTrabajador {

    public Trabajador modeloTrabajador;
    public ConsultasTrabajador consultasTrabajador;
    public IFrmEditarTrabajador ventanaEditarTrabajador;
    public String texto = null;
    public String folio = null;

    public ContextoEditarTrabajador(String textoBotón, String folioTrabajador) {
        modeloTrabajador = new Trabajador();
        consultasTrabajador = new ConsultasTrabajador();
        ventanaEditarTrabajador = new IFrmEditarTrabajador();
        texto = textoBotón;
        folio = folioTrabajador;
    }

}
