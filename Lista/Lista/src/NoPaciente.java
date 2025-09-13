public class NoPaciente {
    public String cpf;
    public int idade;
    public int gravidade;
    public NoPaciente proximo;

    public NoPaciente(String cpf, int idade, int gravidade){
        this.cpf = cpf;
        this.idade = idade;
        this.gravidade = gravidade;
        this.proximo = null;
    }
    
}
