package dominio;

import interfaz.Categoria;

import java.util.Objects;

public class Mercaderia implements Comparable<Mercaderia>{

    private String id;
    private String codigo;
    private String descripcion;
    private boolean fragil;
    private Categoria categoria;

    public Mercaderia(String id, String codigo, String descripcion, boolean fragil, Categoria categoria) {
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fragil = fragil;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isFragil() {
        return fragil;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public int compareTo(Mercaderia o) {
        return this.id.compareTo(o.id);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mercaderia that = (Mercaderia) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() { return id + ";" + codigo + ";" + descripcion + ";" + fragil  + ";" + categoria.getTexto(); }
}
