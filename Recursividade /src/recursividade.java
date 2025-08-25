public interface recursividade {
    public static void primeiraRecursividade(int n){
        System.out.println("Número 1: " + n);
        primeiraRecursividade(n-1);
    }

    public static void segundaRecursividade(int n){
        if (n < 0) {
            return;
        }
        System.out.println("Número 2: " + n);
        segundaRecursividade(n-1);
    }

    public static int multiplicacaoRecursiva(int x, int y){
        if (y == 0){
            return 0;
        } else {
            return x + multiplicacaoRecursiva(x, y - 1);                                                                                                                                                                                                                                                                                                                                                                                                                                                                
        }
    }
}
