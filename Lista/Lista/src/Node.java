public class Node { 
    int elemento;
    Node proximo;
    Node anterior;

    public Node (int elemento){
        this.elemento = elemento;
        this.proximo = null;
        this.anterior = null;
    }
}