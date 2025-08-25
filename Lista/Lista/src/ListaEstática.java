public class ListaEstática {
    int[] elementos;
    int capacidade;
    int posAtual;

    public ListaEstática(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = new int[capacidade];
        this.posAtual = 0;
    }

    public void adicionar(int elemento) {
        if (estaCheia()) {
            throw new IllegalStateException("Lista cheia, não é possível adicionar mais elementos.");
        }
        elementos[posAtual++] = elemento;
    }

    public boolean estaCheia() {
        return posAtual == capacidade;
    }

    public int posicaoAtual(int index){
        if (index < 0 || index >= posAtual) {
            throw new IndexOutOfBoundsException("Posição inválida: " + index);
        }
        return elementos[index];
    }

    public void elementosLista(){
        for(int i = 0; i < posAtual; i++){
            System.out.println("Elemento na posição " + i + ": " + elementos[i]);
        }
    }

    public void removerUltimo(){
        if(posAtual == 0){
            throw new IllegalStateException("Lista vazia, não há elementos para remover.");
        }
        posAtual--;
    }  

    public void removerElemento(int elemento){
        if(posAtual == 0){
            throw new IllegalStateException("Lista vazia, não há elementos para remover.");
        }
        for(int i=0; i<posAtual;i++){
            if(elementos[i] == elemento){
                for(int j=i; j<posAtual-1; j++){
                    elementos[j] = elementos[j+1];
                }
                posAtual--;
                return;
            }
        }
    }

    public boolean inserirInicio(int elemento){
        if(estaCheia()){
            return false;
        }
        elementos[posAtual] = elemento;
        posAtual++;
        return true;
    }

    public void mostrarElementos(){
        if(posAtual == 0){
            System.out.println("Lista vazia, não há placas para mostrar.");
        }
        for(int i=0; i<posAtual; i++){
            System.out.println("Placa na posição " + i + ": " + elementos[i]);
        }
    }

     public boolean buscarElemento(int elemento){
        if(posAtual == 0){
            System.out.println("Lista vazia, não há elementos para buscar.");
        }
        for(int i=0; i<posAtual; i++){
            if(elementos[i] == elemento){
                return true;
            }
        }
        return false;
} 
}