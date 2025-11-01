package ProjetoP2;

import java.util.ArrayList;

public class Usuario {
    private String email;
    private String senha;
    private ArrayList<Filme> filmesFavoritos;
    private ArrayList<Serie> seriesFavoritas;
    private ArrayList<Filme> historicoFilmesAssistidos;
    private ArrayList<Serie> historicoSeriesAssistidas;

    public Usuario(String email, String senha) {
        this.email = email;
        this.senha = senha;
        this.filmesFavoritos = new ArrayList<>();
        this.seriesFavoritas = new ArrayList<>();
        this.historicoFilmesAssistidos = new ArrayList<>();
        this.historicoSeriesAssistidas = new ArrayList<>();
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    public boolean autenticar(String tentativaSenha) {
        return this.senha.equals(tentativaSenha);
    }

    public void adicionarFilmeFavorito(Filme f) {
        if (!filmesFavoritos.contains(f)) {
            filmesFavoritos.add(f);
            System.out.printf("Filme adicionado aos favoritos: %s%n", f.getTitulo());
        } else {
            System.out.printf("Esse filme já está nos favoritos!");
        }
    }

    public void adicionarSerieFavorita(Serie s) {
        if (!seriesFavoritas.contains(s)) {
            seriesFavoritas.add(s);
            System.out.printf("Série adicionada aos favoritos: %s%n", s.getTitulo());
        } else {
            System.out.printf("Essa série já está nos favoritos!");
        }
    }

    public void marcarFilmeAssistido(Filme f) {
        if (!historicoFilmesAssistidos.contains(f)) {
            historicoFilmesAssistidos.add(f);
            System.out.printf("Filme marcado como assistido: %s%n", f.getTitulo());
        }
    }

    public void marcarSerieAssistida(Serie s) {
        if (!historicoSeriesAssistidas.contains(s)) {
            historicoSeriesAssistidas.add(s);
            System.out.printf("Série marcada como assistida: %s%n", s.getTitulo());
        }
    }

    public void visualizarHistorico() {
        System.out.println("===== HISTÓRICO DE FILMES =====");
        if (historicoFilmesAssistidos.isEmpty()) {
            System.out.println("Nenhum filme assistido ainda.");
        } else {
            for (Filme f : historicoFilmesAssistidos) {
                System.out.printf("- %s%n", f.getTitulo());
            }
        }

        System.out.println("===== HISTÓRICO DE SÉRIES =====");
        if (historicoSeriesAssistidas.isEmpty()) {
            System.out.println("Nenhuma série assistida ainda.");
        } else {
            for (Serie s : historicoSeriesAssistidas) {
                System.out.printf("- %s%n", s.getTitulo());
            }
        }
    }

    public void avaliarFilme(Filme f, double nota) {
        f.avaliar(nota);
        System.out.printf("Você avaliou o filme '%s' com nota %.1f%n", f.getTitulo(), nota);
    }

    public void avaliarSerie(Serie s, double nota) {
        s.avaliar(nota);
        System.out.printf("Você avaliou a série '%s' com nota %.1f%n", s.getTitulo(), nota);
    }

    public void listarFavoritos() {
        System.out.println("===== FILMES FAVORITOS =====");
        if (filmesFavoritos.isEmpty()) {
            System.out.println("Nenhum filme favorito.");
        } else {
            for (Filme f : filmesFavoritos) {
                f.exibirInfo();
            }
        }

        System.out.println("===== SÉRIES FAVORITAS =====");
        if (seriesFavoritas.isEmpty()) {
            System.out.println("Nenhuma série favorita.");
        } else {
            for (Serie s : seriesFavoritas) {
                s.exibirInfo();
            }
        }
    }
}
