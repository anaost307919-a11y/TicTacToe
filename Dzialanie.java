import java.io.Serializable;

public
class Dzialanie
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numerRuchu;
    private String gracz;
    private int plansza;
    private int pole;

    public Dzialanie(int numerRuchu, String gracz, int plansza, int pole) {
        this.numerRuchu = numerRuchu;
        this.gracz = gracz;
        this.plansza = plansza;
        this.pole = pole;
    }

    public Dzialanie(int numerRuchu, Gracz terazGra, int plansza, int pole) {
        this.numerRuchu = numerRuchu;
        this.gracz = terazGra.toString();
        this.plansza = plansza;
        this.pole = pole;
    }

    public int getNumerRuchu() {
        return numerRuchu;
    }

    public int getPlansza() {
        return plansza;
    }

    public String getGracz() {
        return gracz;
    }

    public int getPole() {
        return pole;
    }

    public static String pozycja(int i) {
        switch (i) {
            case 1:
                return "LG";
            case 2:
                return "SG";
            case 3:
                return "PG";
            case 4:
                return "LS";
            case 5:
                return "SS";
            case 6:
                return "PS";
            case 7:
                return "LD";
            case 8:
                return "SD";
            case 9:
                return "PD";
            default:
                return "?";
        }
    }

    @Override
    public String toString() {
        return "Dzialanie{" +
                "gracz='" + gracz + '\'' +
                ", numerRuchu=" + numerRuchu +
                ", plansza=" + plansza +
                ", pole=" + pole +
                '}';
    }
}
