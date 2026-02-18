package proyectofinal;

public class ValeCompra {

    private String idVale;
    private Producto producto;
    private Proveedor proveedor;
    private String fechaHora;
    private int cantidad;

    public ValeCompra() {
    }

    public ValeCompra(String idVale, Producto producto, Proveedor proveedor,
            String fechaHora, int cantidad) {
        this.idVale = idVale;
        this.producto = producto;
        this.proveedor = proveedor;
        this.fechaHora = fechaHora;
        this.cantidad = cantidad;
    }

    public String getIdVale() {
        return idVale;
    }

    public void setIdVale(String idVale) {
        this.idVale = idVale;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return producto.getNombre() + " | Cant: " + cantidad + " | " + fechaHora;
    }
}
