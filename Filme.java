package ProjetoP2;

public class Filme {
    private String titulo;
    private String genero;
    private String elenco;
    private int anoLancamento;
    private double avaliacao;
    private String sinopse;
    private boolean maisAssistida;
    private boolean favorita;
    private int duracao;
    private String diretor;

    public Filme(String titulo, String genero, String elenco, int anoLancamento, double avaliacao, String sinopse, boolean maisAssistida, boolean favorita, int duracao, String diretor) {
        this.titulo = titulo;
        this.genero = genero;
        this.elenco = elenco;
        this.anoLancamento = anoLancamento;
        this.avaliacao = avaliacao;
        this.sinopse = sinopse;
        this.maisAssistida = maisAssistida;
        this.favorita = favorita;
        this.duracao = duracao;
        this.diretor = diretor;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getElenco() {
        return elenco;
    }
    public void setElenco(String elenco) {
        this.elenco = elenco;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }
    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public double getAvaliacao() {
        return avaliacao;
    }
    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public String getSinopse() {
        return sinopse;
    }
    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public boolean getMaisAssistida() {
        return maisAssistida;
    }
    public void setMaisAssistida(boolean maisAssistida) {
        this.maisAssistida = maisAssistida;
    }

    public boolean getFavorita() {
        return favorita;
    }
    public void setFavorita(boolean favorita) {
        this.favorita = favorita;
    }

    public int getDuracao() {
        return duracao;
    }
    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getDiretor() {
        return diretor;
    }
    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public void exibirInfo() {
        System.out.println("====================================");
        System.out.printf("%s (%d):%n", titulo, anoLancamento);
        System.out.printf("Duração: %d minutos%n", duracao);
        System.out.printf("Avaliação: %.1f | Gênero: %s%n", avaliacao, genero);
        System.out.printf("Elenco: %s%n", elenco);
        System.out.printf("Diretor: %s%n", diretor);
        System.out.printf("Sinopse: %s%n%n", sinopse);

        if (maisAssistida) {
            System.out.println("★ Mais assistida do catálogo!");
        }
        if (favorita) {
            System.out.println("❤ Favorita do catálogo!");
        }
        System.out.println("====================================");
    }

    public void avaliar(double novaNota) {
        this.avaliacao = novaNota;
    }

    public boolean eMaisAssistida() {
        return maisAssistida;
    }
}

