package proyectofinal;

public interface IPila<T> {
    void push(T elemento);   
    T pop();                 
    T top();                 
    boolean isEmpty();       
}
