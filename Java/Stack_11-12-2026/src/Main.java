import java.util.Stack;

public class Main {

    public static void main (String[] args){


        Stack<Integer> pila = new Stack<>();

        pila.push(10);
        pila.push(20);
        pila.push(30);
        int valore1 = pila.pop();
        pila.pop();
        pila.pop();
        IO.println(pila.isEmpty());

        //pila.pop() --> stackemptyexception
        // su java non esiste overflow perchè gli stack non hanno limite di grandezza
        // c'è solo l'underflow error













    }

}
