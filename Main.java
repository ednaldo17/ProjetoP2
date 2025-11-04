package ProjetoP2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("Bem-vindo ao Catálogo de Mídias!");
        System.out.println("====================================");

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
        cat.adicionarMidia(f1);
        cat.adicionarMidia(f2);
        cat.adicionarMidia(f3);
        cat.adicionarMidia(s1);
        cat.adicionarMidia(s2);
        cat.adicionarMidia(s3);

        System.out.println("\n===============================");
        System.out.println("        CATÁLOGO COMPLETO");
        System.out.println("===============================");
        cat.listarMidias();

        System.out.println("BUSCANDO POR TÍTULO: 'Batman: O Cavaleiro das Trevas'");
        cat.buscarPorTitulo("Batman: O Cavaleiro das Trevas");

        System.out.println("===============================");

        System.out.println("\nBUSCANDO POR GÊNERO: 'Ação'");
        cat.buscarPorGenero("Ação");

        System.out.println("\nMAIS ASSISTIDAS");
        cat.listarMaisAssistidas();

        Usuario user1 = new Usuario("usuario@email.com", "12345");

        user1.adicionarFavorito(f1);
        user1.adicionarFavorito(f2);
        user1.adicionarFavorito(s1);
        user1.adicionarFavorito(s2);

        user1.marcarComoAssistido(f1);
        user1.marcarComoAssistido(f2);
        user1.marcarComoAssistido(s1);
        user1.marcarComoAssistido(s2);

        user1.avaliarMidia(f2, 9.0);
        user1.avaliarMidia(s3, 8.5);

        System.out.println();

        user1.visualizarHistorico();

        System.out.println();

        user1.listarFavoritos();

        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        listaUsuarios.add(user1);

        System.out.printf("Usuário cadastrado: %s%n", listaUsuarios.get(0).getEmail());
        System.out.println("Execução finalizada com sucesso!");

        System.out.println("\n===============================");

        System.out.println("\nRemovendo a mídia 'O Rei Leão' do catálogo...");
        cat.removerMidia("O Rei Leão");

        System.out.println("\nCatálogo após a remoção:");
        cat.listarMidias();
    }
}
