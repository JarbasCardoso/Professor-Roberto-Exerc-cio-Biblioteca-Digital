//Criando Classe ItemBiblioteca ABSTRATA
package Heranca4;
//Importanto java.time.YEAR 

import java.time.Year;

public abstract class ItemBiblioteca {
    private String titulo;
    private String autorOuEditora;
    private int anoPublicacao;

    // Construtor
    public ItemBiblioteca(String titulo, String autorOuEditora, int anoPublicacao) {
        this.titulo = titulo;
        this.autorOuEditora = autorOuEditora;
        this.anoPublicacao = anoPublicacao;
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutorOuEditora() {
        return autorOuEditora;
    }

    public void setAutorOuEditora(String autorOuEditora) {
        this.autorOuEditora = autorOuEditora;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    // Método abstrato (sem corpo, será implementado nas subclasses)
    public abstract void exibirInformacoes();

    // Método concreto para calcular idade
    public int calcularIdadePublicacao() {
        int anoAtual = Year.now().getValue();
        return anoAtual - this.anoPublicacao;
    }
}
