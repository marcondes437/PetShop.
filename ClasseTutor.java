package ProjetoPetShop;

public class ClasseTutor {
    private String nome;
    private String dataNascimento;

    public ClasseTutor(String nome, String dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }
}