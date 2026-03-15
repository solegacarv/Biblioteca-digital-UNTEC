package cl.untec.biblioteca.model;

import java.util.Date;

public class Prestamo {

    private int id;
    private int idLibro;
    private int idUsuario;
    private Date fecha;

    public Prestamo() {
    }

    public Prestamo(int idLibro, int idUsuario, Date fecha) {
        this.idLibro = idLibro;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}