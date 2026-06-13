package Main;

import Tela.TelaMenu;
import Tela.TelaTorre1;
import Viloes.GoblinPequeno;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TelaTorre1 t1 = new TelaTorre1();
        TelaMenu t = new TelaMenu();




        while(true)
        {

           int digitacao = t.MenuPrincipal();

            if(digitacao == 1)
            {
                break;
            }

            else if (digitacao == 2)
            {
                t.MenuComoJogar();
            }

            else { System.exit(0);}


        }



        t1.tela1();




    }
}