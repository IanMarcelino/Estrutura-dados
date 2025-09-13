
public class ListaDuplaEncadeada {
	
	Node cabeca;
	Node cauda;
	int tamanho;
	
	public ListaDuplaEncadeada() {
		cabeca = null;
		cauda = null;
		tamanho = 0;
	}
	
	public void inserirInicio(int elemento) {
		Node node = new Node(elemento);
		if (tamanho == 0) {
			cabeca = node;
			cauda = node;
		} else {
			node.proximo = cabeca;
			cabeca.anterior = node;
			cabeca = node;
		}
		tamanho++;
	}
	
	public void inserirFim(int elemento) {
		Node node = new Node(elemento);
		if (tamanho == 0) {
			cabeca = node;
			cauda = node;
		} else {
			node.anterior = cauda;
			cauda.proximo = node;
			cauda = node;
		}
		tamanho++;
	}
	
	public boolean removerInicio() {
		if (tamanho == 0) {
			return false;
		} else if (tamanho == 1) {
			cabeca = null;
			cauda = null;
			tamanho--;
			return true;
		} else {
			cabeca.proximo.anterior = null;
			cabeca = cabeca.proximo;
			tamanho--;
			return true;
		}
	}
	
	public boolean removerFim() {
		if (tamanho == 0) {
			return false;
		} else if (tamanho == 1) {
			cabeca = null;
			cauda = null;
			tamanho--;
			return true;
		} else {
			cauda.anterior.proximo = null;
			cauda = cauda.anterior;
			tamanho--;
			return true;
		}
	}
	
	public void imprimir() {
        Node atual = cabeca;
        System.out.print("null <-> ");
        while (atual != null) {
            System.out.print(atual.elemento + " <-> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }

    public boolean estaVazia(){
        return cabeca == null;
    }

    public boolean contem (int elemento){
        if (estaVazia()) {
            return false;
        } else {
            Node atual = cabeca;
            while (atual != null){
                if (atual.elemento == elemento) {
                    return true;
                }
                atual = atual.proximo;
            }
            return false;
        }
    }

    public void mostrarListaAoContrario(){
        Node atual = cauda;
        if (estaVazia()) {
            System.out.println("Lista vazia");
        } else {
            while(atual != null){
                System.out.println(atual.elemento);
                atual = atual.anterior;
            }
        }
    }

    public boolean removerNaPosicao(int pos){
        if (pos < 0 || pos >= tamanho) {
            return false;
        } else {
            Node atual = cabeca;
            for(int i=0;  i < pos; i++){
                atual = atual.proximo;
                }
                
            }
        }
    }
