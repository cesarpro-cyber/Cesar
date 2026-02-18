package proyectofinal;

import java.sql.Date;

public class Compra {

    private int idCompra;
    private String comprobante;
    private Date fechaCompra;
    private int idProducto;
    private int idProveedor;

    public Compra() {
    }

    public Compra(int idCompra, String comprobante, Date fechaCompra,
            int idProducto, int idProveedor) {
        this.idCompra = idCompra;
        this.comprobante = comprobante;
        this.fechaCompra = fechaCompra;
        this.idProducto = idProducto;
        this.idProveedor = idProveedor;
    }

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public String getComprobante() {
        return comprobante;
    }

    public void setComprobante(String comprobante) {
        this.comprobante = comprobante;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
}
