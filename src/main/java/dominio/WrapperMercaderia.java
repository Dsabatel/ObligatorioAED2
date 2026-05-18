package dominio;

import java.util.Objects;

public class WrapperMercaderia implements Comparable<WrapperMercaderia>{

    private Mercaderia mercaderia;

    public WrapperMercaderia(Mercaderia mercaderia) {
        this.mercaderia = mercaderia;
    }

    public Mercaderia getMercaderia() {
        return mercaderia;
    }


    @Override
    public int compareTo(WrapperMercaderia o) {
        return this.mercaderia.getCodigo().compareTo(o.getMercaderia().getCodigo());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WrapperMercaderia that = (WrapperMercaderia) o;
        return Objects.equals(mercaderia.getCodigo(), that.mercaderia.getCodigo());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(mercaderia.getCodigo());
    }

    @Override
    public String toString() {
        return mercaderia.toString();
    }
}
