public class Funcionario {

    private int dataDeNascimento;
    private double salario;
    private String tipoDeContrato;
    private String nome;
    private int idade;

    public Funcionario(int dataDeNascimento, double salario, String tipoDeContrato, String nome, int idade) {
        this.dataDeNascimento = dataDeNascimento;
        this.salario = salario;
        this.tipoDeContrato = tipoDeContrato;
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(int dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getTipoDeContrato() {
        return tipoDeContrato;
    }

    public void setTipoDeContrato(String tipoDeContrato) {
        this.tipoDeContrato = tipoDeContrato;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Ano: " + dataDeNascimento + "\nSalario: " + salario + "\nTipo de contrato: " + tipoDeContrato + "\nNome: " + nome + "\nIdade: " + idade + "\n";
    }
}
