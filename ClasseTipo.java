package ProjetoPetShop;

public class ClasseTipo {
    private String nome;
    private String descricao;

    public ClasseTipo(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}