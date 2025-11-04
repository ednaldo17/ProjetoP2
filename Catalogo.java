package ProjetoP2;

import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Midia> listaMidias;

    public Catalogo() {
        listaMidias = new ArrayList<>();
    }

    public void adicionarMidia(Midia m) {
        listaMidias.add(m);
        System.out.println("Mídia adicionada: " + m.getTitulo());
    }

    public void listarMidias() {
        for (Midia m : listaMidias) {
            m.exibirInfo();
            System.out.println("===============================");
        }
    }

    public Midia buscarPorTitulo(String titulo) {
        for (Midia m : listaMidias) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                m.exibirInfo();
                return m;
            }
        }
        System.out.println("Mídia não encontrada.");
        return null;
    }

    public void buscarPorGenero(String genero) {
        for (Midia m : listaMidias) {
            if (m.getGenero().equalsIgnoreCase(genero)) {
                m.exibirInfo();
                System.out.println("===============================");
            }
        }
    }

    public void listarMaisAssistidas() {
        for (Midia m : listaMidias) {
            if (m.getMaisAssistida()) {
                m.exibirInfo();
                System.out.println("===============================");
            }
        }
    }

    public void removerMidia(String titulo) {
    for (int i = 0; i < listaMidias.size(); i++) {
        if (listaMidias.get(i).getTitulo().equalsIgnoreCase(titulo)) {
            listaMidias.remove(i);
            System.out.println("Mídia removida: " + titulo);
            return;
        }
    }
    System.out.println("Mídia não encontrada.");
}

}
