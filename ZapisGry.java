import java.io.Serial;
import java.io.Serializable;

public class ZapisGry implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private StanGry status;
    private boolean vsKomputer;
    private PoziomTrudnosci poziomT;

    public ZapisGry(StanGry status, boolean vsKomputer, PoziomTrudnosci poziomT) {
        this.status = status;
        this.vsKomputer = vsKomputer;
        this.poziomT = poziomT;
    }

    public StanGry getStatus() {
        return status;
    }

    public boolean isVsKomputer() {
        return vsKomputer;
    }

    public PoziomTrudnosci getPoziomT() {
        return poziomT;
    }
}