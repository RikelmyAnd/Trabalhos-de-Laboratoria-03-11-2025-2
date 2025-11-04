package produtos.org.model;

public class Livro extends Produto {
    private String autor;
    private String isbn;

    public Livro(String nome, double preco, String codigoBarras, String autor, String isbn) {
        super(nome, preco, codigoBarras);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
    }
}
