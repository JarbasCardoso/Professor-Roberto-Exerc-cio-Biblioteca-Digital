package Heranca4;

import java.util.ArrayList;

public class BibliotecaDigital {
    private ArrayList<ItemBiblioteca> itens;

    public BibliotecaDigital() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemBiblioteca item) {
        itens.add(item);
    }

    public void listarItens() {
        for (ItemBiblioteca item : itens) {
            item.exibirInformacoes();
            int idade = item.calcularIdadePublicacao();
            System.out.println("Idade da publicação: " + idade + " anos");
            System.out.println();
        }
    }

    public void contarItensPorTipo() {
        int livros = 0;
        int revistas = 0;

        for (ItemBiblioteca item : itens) {
            if (item instanceof Livro) {
                livros++;
            } else if (item instanceof Revista) {
                revistas++;
            }
        }

        System.out.println("Total de Livros: " + livros);
        System.out.println("Total de Revistas: " + revistas);
        System.out.println("Total Geral: " + itens.size());
    }
}

