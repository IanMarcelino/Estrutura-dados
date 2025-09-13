public class FilaPaciente {
    public NoPaciente cabeca;

    public FilaPaciente(){
        this.cabeca = null;
    }

    public boolean inserirPaciente(String cpf, int idade, int gravidade){
        NoPaciente novoPaciente = new NoPaciente(cpf, idade, gravidade);
        
        if (cabeca == null) {
            cabeca = novoPaciente;
            return true;
        }else {
            NoPaciente atual = cabeca;
            while(cabeca.proximo != null){
                atual = atual.proximo;
            }
            atual.proximo = novoPaciente;
            return true;
        }
    }
}
