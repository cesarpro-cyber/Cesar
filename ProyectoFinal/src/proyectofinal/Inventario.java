package proyectofinal;

public class Inventario {
    private LinkedList<ValeCompra> almacen;
    private LinkedList<ValeCompra> exhibicion;
    private Pila<ValeCompra> pilaUltimos5;

    public Inventario() {
        almacen = new LinkedList<>();
        exhibicion = new LinkedList<>();
        pilaUltimos5 = new Pila<>();
    }

    
    public void agregarAlmacen(ValeCompra vale) {
        almacen.add(vale);
        pilaUltimos5.push(vale);
        pilaUltimos5.limitar5();
    }

 
    public void pasarAExhibicion(int index) {
        ValeCompra vale = almacen.get(index);
        if (vale != null) {
            almacen.remove(index);   // usa remove(int index)
            exhibicion.add(vale);
        }
    }


    public LinkedList<ValeCompra> getAlmacen() {
        return almacen;
    }

    public LinkedList<ValeCompra> getExhibicion() {
        return exhibicion;
    }

    public Pila<ValeCompra> getUltimos5() {
        return pilaUltimos5;
    }
}
