public class SomaVetorial {
    public int somaVetorialIterativa(int[] vet) {
        int soma = 0;
        for (int i = 0; i < vet.length; i++) {
            soma += vet[i];
        }
        return soma;
    }

    public int somaVetorialRecursiva(int[] vet, int index) {
        if (index == vet.length) {
            return 0;
        }
        return vet[index] + somaVetorialRecursiva(vet, index + 1);
    }

    public boolean ehPalindromo(String s){
        int ini = 0;
        int fim = s.length() - 1;
        while (ini <= fim) {
            if (s.charAt(ini) != s.charAt(fim)) {
                return false;
            }
            ini++;
            fim--;
        }
        return true;
    }
}
