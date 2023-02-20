//Creacion de la clase Trabajador
package Model;

import java.sql.Date;

public class Trabajador {
    private String Folio_Trabajador; 
    private String Nombre_Trabajador; 
    private String CURP_Trabajador; 
    private String RFC_Trabajador; 
    private Date Fecha_Antiguedad; 
    private String Área_Trabajador; 
    private String Turno_Trabajador; 
    private String Puesto_Trabajador;
    private Double SalarioDiario_Trabajador;

    public String getFolio_Trabajador() {
        return Folio_Trabajador;
    }

    public void setFolio_Trabajador(String Folio_Trabajador) {
        this.Folio_Trabajador = Folio_Trabajador;
    }

    public String getNombre_Trabajador() {
        return Nombre_Trabajador;
    }

    public void setNombre_Trabajador(String Nombre_Trabajador) {
        this.Nombre_Trabajador = Nombre_Trabajador;
    }

    public String getCURP_Trabajador() {
        return CURP_Trabajador;
    }

    public void setCURP_Trabajador(String CURP_Trabajador) {
        this.CURP_Trabajador = CURP_Trabajador;
    }

    public String getRFC_Trabajador() {
        return RFC_Trabajador;
    }

    public void setRFC_Trabajador(String RFC_Trabajador) {
        this.RFC_Trabajador = RFC_Trabajador;
    }

    public Date getFecha_Antiguedad() {
        return Fecha_Antiguedad;
    }

    public void setFecha_Antiguedad(Date Fecha_Antiguedad) {
        this.Fecha_Antiguedad = Fecha_Antiguedad;
    }

    public String getÁrea_Trabajador() {
        return Área_Trabajador;
    }

    public void setÁrea_Trabajador(String Área_Trabajador) {
        this.Área_Trabajador = Área_Trabajador;
    }

    public String getTurno_Trabajador() {
        return Turno_Trabajador;
    }

    public void setTurno_Trabajador(String Turno_Trabajador) {
        this.Turno_Trabajador = Turno_Trabajador;
    }

    public String getPuesto_Trabajador() {
        return Puesto_Trabajador;
    }

    public void setPuesto_Trabajador(String Puesto_Trabajador) {
        this.Puesto_Trabajador = Puesto_Trabajador;
    }

    public Double getSalarioDiario_Trabajador() {
        return SalarioDiario_Trabajador;
    }

    public void setSalarioDiario_Trabajador(Double SalarioDiario_Trabajador) {
        this.SalarioDiario_Trabajador = SalarioDiario_Trabajador;
    }
    
    
}
