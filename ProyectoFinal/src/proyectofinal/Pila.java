package proyectofinal;

import java.util.ArrayList;

public class Pila<T> {


    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    private Nodo<T> tope;
    private int tamaño;

    public Pila() {
        tope = null;
        tamaño = 0;
    }


    public void push(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamaño++;

        limitar5();
    }


    public T pop() {
        if (tope == null) return null;

        T dato = tope.dato;
        tope = tope.siguiente;
        tamaño--;
        return dato;
    }


    public T top() {
        return (tope == null) ? null : tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }


    public void limitar5() {
        if (tamaño <= 5) return;


        Nodo<T> actual = tope;
        int contador = 1;

        while (contador < 5 && actual != null) {
            actual = actual.siguiente;
            contador++;
        }


        if (actual != null) {
            actual.siguiente = null; // cortar la lista
        }

        tamaño = 5;
    }


    public ArrayList<T> getElementos() {
        ArrayList<T> lista = new ArrayList<>();
        Nodo<T> actual = tope;

        while (actual != null) {
            lista.add(actual.dato);
            actual = actual.siguiente;
        }

        return lista;
    }
}
