package Model;

public class Capacitacion {

    private int idcapacitacion;
    private String nombre_capacitacion;
    private String descripcion;
    private String fecha_inicio;
    private String fecha_cierre;
    private String tipo;
    private double num_horas;
    private double horas_persona;
    private int num_personas;
    private int asistencia;
    private String stutus;

    public String getStutus() {
        return stutus;
    }

    public void setStutus(String stutus) {
        this.stutus = stutus;
    }

    public int getIdcapacitacion() {
        return idcapacitacion;
    }

    public void setIdcapacitacion(int idcapacitacion) {
        this.idcapacitacion = idcapacitacion;
    }

    public String getNombre_capacitacion() {
        return nombre_capacitacion;
    }

    public void setNombre_capacitacion(String nombre_capacitacion) {
        this.nombre_capacitacion = nombre_capacitacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(String fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public String getFecha_cierre() {
        return fecha_cierre;
    }

    public void setFecha_cierre(String fecha_cierre) {
        this.fecha_cierre = fecha_cierre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getNum_horas() {
        return num_horas;
    }

    public void setNum_horas(double num_horas) {
        this.num_horas = num_horas;
    }

    public int getNum_personas() {
        return num_personas;
    }

    public void setNum_personas(int num_personas) {
        this.num_personas = num_personas;
    }

    public double getHoras_persona() {
        return horas_persona;
    }

    public void setHoras_persona(double horas_persona) {
        this.horas_persona = horas_persona;
    }

    public int getAsistencia() {
        return asistencia;
    }

    public void setAsistencia(int asistencia) {
        this.asistencia = asistencia;
    }
}
