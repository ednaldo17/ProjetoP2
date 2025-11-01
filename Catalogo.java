package ProjetoP2;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Filme> listaFilmes;
    private ArrayList<Serie> listaSeries;

    public Catalogo() {
        listaFilmes = new ArrayList<>();
        listaSeries = new ArrayList<>();
    }

    public void adicionarFilme(Filme filme) {
        listaFilmes.add(filme);
    }

    public void adicionarSerie(Serie serie) {
        listaSeries.add(serie);
    }

    public void listarMidias() {
        System.out.println("===== FILMES =====");
        for (Filme f : listaFilmes) {
            f.exibirInfo();
        }

        System.out.println("===== SÉRIES =====");
        for (Serie s : listaSeries) {
            s.exibirInfo();
        }    

    }

    public void buscarPorTitulo(String titulo) {
        boolean achou = false;

        for (Filme f : listaFilmes) {
            if (f.getTitulo().equalsIgnoreCase(titulo)) {
                f.exibirInfo();
                achou = true;
            }
        }

        for (Serie s : listaSeries) {
            if (s.getTitulo().equalsIgnoreCase(titulo)) {
                s.exibirInfo();
                achou = true;
            }
        }

        if (!achou) {
            System.out.printf("Nenhuma mídia encontrada com o título: %s%n", titulo);
        }
    }

    public void buscarPorGenero(String genero) {
        boolean achou = false;

        for (Filme f : listaFilmes) {
            if (f.getGenero().equalsIgnoreCase(genero)) {
                f.exibirInfo();
                achou = true;
            }
        }

        for (Serie s : listaSeries) {
            if (s.getGenero().equalsIgnoreCase(genero)) {
                s.exibirInfo();
                achou = true;
            }
        }

        if (!achou) {
            System.out.printf("Nenhuma mídia encontrada com o gênero: %s%n", genero);
        }
    }

    public void listarMaisAssistidas() {
        boolean achou = false;
        System.out.println("===== MAIS ASSISTIDAS =====");

        for (Filme f : listaFilmes) {
            if (f.getMaisAssistida()) {
                f.exibirInfo();
                achou = true;
            }
        }

        for (Serie s : listaSeries) {
            if (s.getMaisAssistida()) {
                s.exibirInfo();
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nenhuma mídia marcada como 'mais assistida'.");
        }
    }

    public void removerMidia(String titulo) {
        for (Filme f : listaFilmes) {
            if (f.getTitulo().equalsIgnoreCase(titulo)) {
                listaFilmes.remove(f);
                System.out.printf("Filme removido: %s%n", titulo);
                return;
            }
        }

        for (Serie s : listaSeries) {
            if (s.getTitulo().equalsIgnoreCase(titulo)) {
                listaSeries.remove(s);
                System.out.printf("Série removida: %s%n", titulo);
                return;
            }
        }

        System.out.printf("Nenhuma mídia encontrada com o título: %s%n", titulo);
    }

}
