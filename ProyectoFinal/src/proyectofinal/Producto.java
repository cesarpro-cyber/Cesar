package proyectofinal;

public class Producto {

    private int idProducto;
    private String nombre;
    private int idCategoria;
    private int cantidadAlmacen;
    private int cantidadExhibicion;
    private String fechaHora;

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Producto() {
    }

    public Producto(int idProducto, String nombre, int idCategoria,
            int cantidadAlmacen, int cantidadExhibicion) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.cantidadAlmacen = cantidadAlmacen;
        this.cantidadExhibicion = cantidadExhibicion;
    }

    
    public Producto(int idProducto, String nombre, int idCategoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.idCategoria = idCategoria;
        this.cantidadAlmacen = 0;
        this.cantidadExhibicion = 0;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getCantidadAlmacen() {
        return cantidadAlmacen;
    }

    public void setCantidadAlmacen(int cantidadAlmacen) {
        this.cantidadAlmacen = cantidadAlmacen;
    }

    public int getCantidadExhibicion() {
        return cantidadExhibicion;
    }

    public void setCantidadExhibicion(int cantidadExhibicion) {
        this.cantidadExhibicion = cantidadExhibicion;
    }
}
