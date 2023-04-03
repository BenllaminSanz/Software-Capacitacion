package Model;

public class Certificado {

    private int idcertificacion;
    private String nombre_certificacion;
    private String descripcion_certificado;

    public int getIdcertificacion() {
        return idcertificacion;
    }

    public void setIdcertificacion(int idcertificacion) {
        this.idcertificacion = idcertificacion;
    }

    public String getNombre_certificacion() {
        return nombre_certificacion;
    }

    public void setNombre_certificacion(String nombre_certificacion) {
        this.nombre_certificacion = nombre_certificacion;
    }

    public String getDescripcion_certificado() {
        return descripcion_certificado;
    }

    public void setDescripcion_certificado(String descripcion_certificado) {
        this.descripcion_certificado = descripcion_certificado;
    }
}
