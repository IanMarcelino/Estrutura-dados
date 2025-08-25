public interface  fatorial {
    public static int calculoFatorial (int n){
        int produto = 1; 
        for (int i = 1; i <= n; i++) {
            produto *= i;
        }        
        return produto;
    }
    public static int fatorial(int n){
        if (n == 0) {
            return 1;
        } else {
            return n * fatorial(n - 1);
        }
    }
    
    public static int potenciaRecursiva(int b, int e) {
        if (e==0){
            return 1;
        } else {
                return b * potenciaRecursiva(b, e - 1);
            }
        }
}
