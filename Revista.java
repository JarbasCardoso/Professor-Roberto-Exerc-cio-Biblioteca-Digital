package Heranca4;

public class Revista extends ItemBiblioteca {
    private int numeroEdicao;

    public Revista(String titulo, String editora, int anoPublicacao, int numeroEdicao) {
        super(titulo, editora, anoPublicacao);
        this.numeroEdicao = numeroEdicao;
    }

    public int getNumeroEdicao() {
        return numeroEdicao;
    }

    public void setNumeroEdicao(int numeroEdicao) {
        this.numeroEdicao = numeroEdicao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("=== REVISTA ===");
        System.out.println("Título: " + getTitulo());
        System.out.println("Editora: " + getAutorOuEditora());
        System.out.println("Ano de Publicação: " + getAnoPublicacao());
        System.out.println("Número da Edição: " + getNumeroEdicao());
    }
}

