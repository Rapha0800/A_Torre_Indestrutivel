package Torre;

public class TorreLista {

    private int numT;
    private static int cont = 1;

    public TorreLista() {
        numT = cont++;
    }

    public int getNumT() {
        return numT;
    }
}
