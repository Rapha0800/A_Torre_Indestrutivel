package Torre;

import Viloes.GoblinPequeno;

public class Torre1 {

   private TorreLista t1 = new TorreLista();
   private GoblinPequeno g1 = new GoblinPequeno();
   private GoblinPequeno g2 = new GoblinPequeno();
   private GoblinPequeno g3 = new GoblinPequeno();

    //getters
    public GoblinPequeno getG1() {
        return g1;
    }

    public GoblinPequeno getG2() {
        return g2;
    }

    public GoblinPequeno getG3() {
        return g3;
    }

    public TorreLista getT1() {
        return t1;
    }

    //setters
    public void setG1(GoblinPequeno g1) {
        this.g1 = g1;
    }

    public void setG2(GoblinPequeno g2) {
        this.g2 = g2;
    }

    public void setG3(GoblinPequeno g3) {
        this.g3 = g3;
    }
}
