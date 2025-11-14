package Heranca4;

public class BibliotecaApp {
    public static void main(String[] args) {

        BibliotecaDigital biblioteca = new BibliotecaDigital();

        // Adicionando os itens conforme o enunciado
        biblioteca.adicionarItem(new Livro("Java Básico", "João Silva", 2015, 300));
        biblioteca.adicionarItem(new Livro("Estruturas de Dados", "Maria Souza", 2018, 450));
        biblioteca.adicionarItem(new Revista("Tech News", "Editora Tech", 2020, 12));
        biblioteca.adicionarItem(new Revista("Ciência Hoje", "Editora Ciência", 2019, 45));
        biblioteca.adicionarItem(new Livro("Design Patterns", "Erich Gamma et al.", 1994, 500));
        biblioteca.adicionarItem(new Livro("O Guia do Mochileiro", "Douglas Adams", 1979, 224));
        biblioteca.adicionarItem(new Revista("Natureza Viva", "Editora Ambiental", 2023, 55));
        biblioteca.adicionarItem(new Revista("História em Foco", "Editora Saber", 2022, 18));
        biblioteca.adicionarItem(new Livro("A Arte da Guerra", "Sun Tzu (Edição Moderna)", 2005, 150));
        biblioteca.adicionarItem(new Livro("Inteligência Artificial: Uma Abordagem Moderna",
                "Stuart Russell e Peter Norvig", 2010, 1152));
        biblioteca.adicionarItem(new Revista("Saúde & Bem-Estar", "Editora Viva", 2024, 1));
        biblioteca.adicionarItem(new Revista("Automóvel Clássico", "Editora Rodas", 2017, 33));

        // Exibir informações e contar os tipos
        biblioteca.listarItens();
        biblioteca.contarItensPorTipo();
    }
}

