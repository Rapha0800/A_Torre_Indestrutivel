package Tela;

import Torre.Torre1;
import Torre.TorreLista;
import Viloes.GoblinPequeno;

public class TelaTorre1 {

    Torre1 t1 = new Torre1();
    TorreLista teste = new TorreLista();

    public void tela1()
    {

        System.out.println("--------------------------------------------");
        System.out.println("Voce está na Torre " + t1.getT1().getNumT());
        System.out.println("--------------------------------------------");
        System.out.println("E apareceram 3 goblins para te enfrentar");

        System.out.println(t1.getG1());
        System.out.println(t1.getG2());
        System.out.println(t1.getG3());



    }


}
