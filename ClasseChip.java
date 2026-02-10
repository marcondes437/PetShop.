package ProjetoPetShop;

public class ClasseChip {
    private String codigo;
    private String localColocacao;
    private String status;

    public ClasseChip(String codigo, String localColocacao, String status) {
        this.codigo = codigo;
        this.localColocacao = localColocacao;
        this.status = status;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getLocalColocacao() {
        return localColocacao;
    }

    public String getStatus() {
        return status;
    }
}