package proyectofinal;

        
class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

public class LinkedList<T> implements ILinkedList<T> {
    private Nodo<T> cabeza;
    private int tamaño;

    public LinkedList() {
        cabeza = null;
        tamaño = 0;
    }


    public void add(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }


    public T remove(int index) {
        if (index < 0 || index >= tamaño) return null;

        if (index == 0) {
            T dato = cabeza.dato;
            cabeza = cabeza.siguiente;
            tamaño--;
            return dato;
        }

        Nodo<T> actual = cabeza;
        for (int i = 0; i < index - 1; i++) {
            actual = actual.siguiente;
        }

        T dato = actual.siguiente.dato;
        actual.siguiente = actual.siguiente.siguiente;
        tamaño--;
        return dato;
    }


    public boolean remove(T elemento) {
        if (cabeza == null) return false;

        if (cabeza.dato.equals(elemento)) {
            cabeza = cabeza.siguiente;
            tamaño--;
            return true;
        }

        Nodo<T> actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(elemento)) {
                actual.siguiente = actual.siguiente.siguiente;
                tamaño--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }


    public T get(int index) {
        if (index < 0 || index >= tamaño) return null;
        Nodo<T> actual = cabeza;
        for (int i = 0; i < index; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }


    public int size() {
        return tamaño;
    }


    public boolean isEmpty() {
        return tamaño == 0;
    }
}
