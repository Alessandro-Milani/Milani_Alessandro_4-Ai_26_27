import java.util.Queue;
import java.util.LinkedList;

public class Main {

    public static void main (String[] args){

        Queue<Integer> nome_coda = new LinkedList<>();

        nome_coda.offer(10); //aggiunge elemento

        int n = nome_coda.poll(); //rimuove elemento (FIFO) e te lo ritorna. se la coda è vuota da null

        nome_coda.peek(); //restituisce elemento in testa, se non c'è nulla da null

        nome_coda.size(); //da il numero di elementi nella coda











    }



}
