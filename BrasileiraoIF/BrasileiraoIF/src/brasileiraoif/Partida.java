package brasileiraoif;

public class Partida {
    private Times time1;
    private Times time2;
    private int golsTime1;
    private int golsTime2;
    private int cartoesAmarelosTime1;
    private int cartoesAmarelosTime2;
    private int cartoesVermelhosTime1;
    private int cartoesVermelhosTime2;

    public Partida(Times time1, Times time2, int golsTime1, int golsTime2, 
                   int cartoesAmarelosTime1, int cartoesAmarelosTime2, 
                   int cartoesVermelhosTime1, int cartoesVermelhosTime2) {
        this.time1 = time1;
        this.time2 = time2;
        this.golsTime1 = golsTime1;
        this.golsTime2 = golsTime2;
        this.cartoesAmarelosTime1 = cartoesAmarelosTime1;
        this.cartoesAmarelosTime2 = cartoesAmarelosTime2;
        this.cartoesVermelhosTime1 = cartoesVermelhosTime1;
        this.cartoesVermelhosTime2 = cartoesVermelhosTime2;
    }

    public void atualizarTimes() {
        if (golsTime1 > golsTime2) {
            time1.setPontos(time1.getPontos() + 3);
        } else if (golsTime1 < golsTime2) {
            time2.setPontos(time2.getPontos() + 3);
        } else {
            time1.setPontos(time1.getPontos() + 1);
            time2.setPontos(time2.getPontos() + 1);
        }

        
        time1.setSaldoGols(time1.getSaldoGols() + (golsTime1 - golsTime2));
        time2.setSaldoGols(time2.getSaldoGols() + (golsTime2 - golsTime1));

        
        time1.setGolsPro(time1.getGolsPro() + golsTime1);
        time2.setGolsPro(time2.getGolsPro() + golsTime2);

        
        time1.setMenorQuantCardYellow(time1.getMenorQuantCardYellow() + cartoesAmarelosTime1);
        time2.setMenorQuantCardYellow(time2.getMenorQuantCardYellow() + cartoesAmarelosTime2);
        time1.setMenorQuantCardRed(time1.getMenorQuantCardRed() + cartoesVermelhosTime1);
        time2.setMenorQuantCardRed(time2.getMenorQuantCardRed() + cartoesVermelhosTime2);
    }
}

