package Heranca4;

public class Livro extends ItemBiblioteca {
    private int numeroPaginas;

    public Livro(String titulo, String autor, int anoPublicacao, int numeroPaginas) {
        super(titulo, autor, anoPublicacao);
        this.numeroPaginas = numeroPaginas;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("=== LIVRO ===");
        System.out.println("Título: " + getTitulo());
        System.out.println("Autor: " + getAutorOuEditora());
        System.out.println("Ano de Publicação: " + getAnoPublicacao());
        System.out.println("Número de Páginas: " + getNumeroPaginas());
    }
}
