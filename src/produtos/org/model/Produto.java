package produtos.org.model;

public class Produto {
    private String nome;
    private double preco;
    private String codigoBarras;

    public Produto(String nome, double preco, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.codigoBarras = codigoBarras;
    }

    public void exibirInfo(){
        System.out.println("Nome do produto: " + nome);
        System.out.println("Preço: R$" + preco);
        System.out.println("Codigo do produto: " + codigoBarras);
    }

    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public String getCodigoBarras() {
        return codigoBarras;
    }
}
