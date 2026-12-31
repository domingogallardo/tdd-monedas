public class Moneda {
    protected int cantidad;
    protected String denominacion;

    protected Moneda(int cantidad, String denominacion) {
        this.cantidad = cantidad;
        this.denominacion = denominacion;
    }

    static public Moneda dolar(int cantidad) {
        return new Moneda(cantidad, "USD");
    }

    static public Moneda euro(int cantidad) {
        return new Moneda(cantidad, "EUR");
    }

    static public Moneda pound(int cantidad) {
        return new Moneda(cantidad, "PND");
    }

    public Moneda multiplicadoPor(int factor) {
        return new Moneda(cantidad * factor, denominacion);
    }

    public String denominacion() {
        return denominacion;
    }

    public boolean equals(Object object) {
        Moneda moneda = (Moneda) object;
        return this.cantidad == moneda.cantidad &&
                this.denominacion == moneda.denominacion;
    }
}
