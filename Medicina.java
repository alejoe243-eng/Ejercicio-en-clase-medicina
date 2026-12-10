public class Medicina {

    private String codigo;
    private String nombre;
    private String laboratorio;
    private int cantidad;
    private double precioUnitario;

    public Medicina(String codigo, String nombre, String laboratorio, int cantidad, double precioUnitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getLaboratorio() {
        return this.laboratorio;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public double getPrecioUnitario() {
        return this.precioUnitario;
    }
}
