package brasileiraoif;

public class Times {
    private String nome;
    private int pontos;
    private int saldoGols;
    private int golsPro;
    private int menorQuantCardRed;
    private int menorQuantCardYellow;

    public Times(String nome,int pontos, int saldoGols, int golsPro, int menorQuantCardRed, int menorQuantCardYellow) {
        this.nome = nome;
        this.pontos = pontos;
        this.saldoGols = saldoGols;
        this.golsPro = golsPro;
        this.menorQuantCardRed = menorQuantCardRed;
        this.menorQuantCardYellow = menorQuantCardYellow;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontos() {
        return pontos;
    }

    public String getNome() {
        return nome;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public int getSaldoGols() {
        return saldoGols;
    }

    public void setSaldoGols(int saldoGols) {
        this.saldoGols = saldoGols;
    }

    public int getGolsPro() {
        return golsPro;
    }

    public void setGolsPro(int golsPro) {
        this.golsPro = golsPro;
    }

    public int getMenorQuantCardRed() {
        return menorQuantCardRed;
    }

    public void setMenorQuantCardRed(int menorQuantCardRed) {
        this.menorQuantCardRed = menorQuantCardRed;
    }

    public int getMenorQuantCardYellow() {
        return menorQuantCardYellow;
    }

    public void setMenorQuantCardYellow(int menorQuantCardYellow) {
        this.menorQuantCardYellow = menorQuantCardYellow;
    }
    
}
