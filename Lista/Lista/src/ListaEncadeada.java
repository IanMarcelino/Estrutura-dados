public class ListaEncadeada {
    Node cabeca;
    int tamanho;

    public ListaEncadeada(){
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionarFim(int elemento){
        Node node = new Node(elemento);
        if (cabeca ==null) {
            cabeca = node;
        } else {
            Node atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo;
        } 
            atual.proximo = node;            
        }
        tamanho++;
    }

    public void mostrarElementos(){
        if(cabeca == null){
            System.out.println("Lista vazia, não há placas para mostrar.");
        } else {
            Node atual = cabeca;
            while (atual != null) {
                System.out.print(atual.elemento + "-->");
                atual = atual.proximo;
            }
        }
    }

    public void tamanhoLista(){
        int tamanho = 0;
        Node atual = cabeca;
        while (atual != null) {
            tamanho++;
            atual = atual.proximo;
        }
        System.out.println("Tamanho da lista: " + tamanho);
    }

    public void limparLista(){
        cabeca = null;
        tamanho = 0;
    }
    
    public boolean estaVazia(){
        return tamanho == 0;
    }

    public void removerUltimo(){
        if (cabeca == null) {
            System.out.println("Lista vazia, não há elementos para remover.");
            return;
        }
        if (cabeca.proximo == null) {
            cabeca = null;
        } else {
            Node atual = cabeca;
            while (atual.proximo.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = null;
        }
        tamanho--;
    }

    public boolean removerUltima(){
        if (cabeca == null) {
            return false;
        }
        if (cabeca.proximo == null) {
            cabeca = null;
            tamanho--;
            return true;
        }
        Node atual = cabeca;
        while (atual.proximo.proximo != null) {
            atual = atual.proximo;
        }
        atual.proximo = null;
        tamanho--;
        return true;
    }

    public void adicionarInicio(int elemento){
        if (cabeca == null) {
            System.out.println("Lista vazia");
        }
        Node nodeAdd = new Node(elemento);
        nodeAdd.proximo = cabeca;
        cabeca = nodeAdd;
        tamanho++;
    }

}
