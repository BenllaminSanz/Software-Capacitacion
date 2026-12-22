package Model;

public class HistorialCurso {
    private int idHistorialCurso;
    private String nombre_Taller;
    private int idCurso;
    private String nombre_Curso;
    private String fecha_inicio;
    private String fecha_estimada;
    private String fecha_cierre;
    private double tiempo_estimado;
    private int asistentes_estimados;
    private int num_asistentes;
    private double horas_asistente;
    private String status_curso;

    public int getIdHistorialCurso() {
        return idHistorialCurso;
    }

    public void setIdHistorialCurso(int idHistorialCurso) {
        this.idHistorialCurso = idHistorialCurso;
    }

    public String getNombre_Taller() {
        return nombre_Taller;
    }

    public void setNombre_Taller(String nombre_Taller) {
        this.nombre_Taller = nombre_Taller;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombre_Curso() {
        return nombre_Curso;
    }

    public void setNombre_Curso(String nombre_Curso) {
        this.nombre_Curso = nombre_Curso;
    }

    public String getFecha_inicio() {
        return fecha_inicio;
    }

    public void setFecha_inicio(String fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public String getFecha_estimada() {
        return fecha_estimada;
    }

    public void setFecha_estimada(String fecha_estimada) {
        this.fecha_estimada = fecha_estimada;
    }

    public String getFecha_cierre() {
        return fecha_cierre;
    }

    public void setFecha_cierre(String fecha_cierre) {
        this.fecha_cierre = fecha_cierre;
    }

    public double getTiempo_estimado() {
        return tiempo_estimado;
    }

    public void setTiempo_estimado(double tiempo_estimado) {
        this.tiempo_estimado = tiempo_estimado;
    }

    public int getAsistentes_estimados() {
        return asistentes_estimados;
    }

    public void setAsistentes_estimados(int asistentes_extimados) {
        this.asistentes_estimados = asistentes_extimados;
    }

    public int getNum_asistentes() {
        return num_asistentes;
    }

    public void setNum_asistentes(int num_asistentes) {
        this.num_asistentes = num_asistentes;
    }

    public double getHoras_asistente() {
        return horas_asistente;
    }

    public void setHoras_asistente(double horas_asistente) {
        this.horas_asistente = horas_asistente;
    }

    public String getStatus_curso() {
        return status_curso;
    }

    public void setStatus_curso(String status_curso) {
        this.status_curso = status_curso;
    }
}
