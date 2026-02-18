package proyectofinal;

public interface ILinkedList<T> {

    void add(T elemento);              

    T remove(int index);               

    boolean remove(T elemento);        

    T get(int index);                 

    int size();                        

    boolean isEmpty();                 
}
