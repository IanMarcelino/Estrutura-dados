public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        int[] vetor = {1, 2, 3, 4, 5};
        SomaVetorial somaVet = new SomaVetorial();
        int soma = somaVet.somaVetorialRecursiva(vetor, 0);
        System.out.println("Soma do vetor: " + soma);

        String name = "ian marcelino";

        char primeiro = name.charAt(0);

        char ultimo = name.charAt(name.length() - 1);

        
    }
}
