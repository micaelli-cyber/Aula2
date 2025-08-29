
public class Idade {
   
    private int anoNascimento;
    private int anoAtual;
    private int Idade;
    public Idade(int anoNascimento, int anoAtual, int idade) {
        this.anoNascimento = anoNascimento;
        this.anoAtual = anoAtual;
        Idade = idade;
    }
    public Idade() {
    }
    public int getAnoNascimento() {
        return anoNascimento;
    }
    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }
    public int getAnoAtual() {
        return anoAtual;
    }
    public void setAnoAtual(int anoAtual) {
        this.anoAtual = anoAtual;
    }
    public int getIdade() {
        return Idade;
    }
    public void setIdade(int idade) {
        Idade = idade;
    }


}
