package ProjetoP2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Filme f1 = new Filme(
            "Vingadores: Ultimato",
            "Ação",
            "Robert Downey Jr., Chris Evans, Scarlett Johansson",
            2019,
            9.2,
            "Os Vingadores se unem para derrotar Thanos e reverter o estalar de dedos.",
            true,
            true,
            181,
            "Anthony e Joe Russo"
            );

        Filme f2 = new Filme(
            "O Rei Leão",
            "Animação", 
            "Donald Glover, Beyoncé, James Earl Jones",
            2019,
            8.5,
            "O jovem leão Simba deve aceitar seu destino como rei após a morte de seu pai.",
            false,
            true,
            118,
            "Jon Favreau"
            );
        
        Filme f3 = new Filme(
            "Batman: O Cavaleiro das Trevas",
            "Ação",
            "Christian Bale, Heath Ledger, Aaron Eckhart",
            2008,
            9.0,
            "Batman enfrenta o Coringa, um criminoso que deseja espalhar o caos em Gotham.",
            true,
            false,
            152,
            "Christopher Nolan"
        );

        Serie s1 = new Serie(
            "Game of Thrones",
            "Fantasia",
            "Emilia Clarke, Kit Harington, Peter Dinklage",
            2011,
            9.3,
            "Famílias nobres lutam pelo controle do Trono de Ferro em Westeros.",
            true,
            false,
            8,
            73
        );

        Serie s2 = new Serie(
            "Breaking Bad",
            "Drama",
            "Bryan Cranston, Aaron Paul, Anna Gunn",
            2008,
            9.5,
            "Um professor de química se torna produtor de metanfetamina para sustentar sua família.",
            true,
            true,
            5,
            62
        );

        Serie s3 = new Serie(
            "Loki",
            "Ficção Científica",
            "Tom Hiddleston, Owen Wilson, Sophia Di Martino",
            2021,
            8.3,
            "Loki se envolve em aventuras no tempo após roubar o Tesseract.",
            false,
            true,
            2,
            12
        );

        Catalogo cat = new Catalogo();
        cat.adicionarFilme(f1);
        cat.adicionarFilme(f2);
        cat.adicionarFilme(f3);
        
        cat.adicionarSerie(s1);
        cat.adicionarSerie(s2);
        cat.adicionarSerie(s3);

        System.out.println("\n===== CATÁLOGO COMPLETO =====");
        cat.listarMidias();

        System.out.println("\n--- BUSCANDO POR TÍTULO ---");
        cat.buscarPorTitulo("Batman: O Cavaleiro das Trevas");

        System.out.println("\n--- BUSCANDO POR GÊNERO ---");
        cat.buscarPorGenero("Ação");

        System.out.println("\n--- MAIS ASSISTIDAS ---");
        cat.listarMaisAssistidas();

        Usuario user1 = new Usuario("usuario@email.com", "12345");

        user1.adicionarFilmeFavorito(f1);
        user1.adicionarFilmeFavorito(f2);
        user1.adicionarSerieFavorita(s1);
        user1.adicionarSerieFavorita(s2);

        user1.marcarFilmeAssistido(f1);
        user1.marcarFilmeAssistido(f2);
        user1.marcarSerieAssistida(s1);
        user1.marcarSerieAssistida(s2);

        user1.avaliarFilme(f2, 9.0);
        user1.avaliarSerie(s3, 8.5);

        System.out.println("\n--- HISTÓRICO DE MÍDIAS ASSISTIDAS ---");
        user1.visualizarHistorico();

        System.out.println("\n--- FAVORITOS ---");
        user1.listarFavoritos();

        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        listaUsuarios.add(user1);

        System.out.printf("\nUsuário cadastrado: %s\n", listaUsuarios.get(0).getEmail());

        System.out.println("\n--- TESTE DE LOGIN ---");
        if (user1.autenticar("12345")) {
            System.out.println("Login bem-sucedido!");
        } else {
            System.out.println("Senha incorreta!");
        }
    }
}
