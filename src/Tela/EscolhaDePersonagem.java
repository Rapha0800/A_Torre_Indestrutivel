package Tela;

import Herois.Curandeiro.Alquime;
import Herois.Curandeiro.Lif;
import Herois.Dano.Rex;
import Herois.Dano.Vort;
import Herois.Tanque.Bloom;
import Herois.Tanque.Hagnar;

public class EscolhaDePersonagem {

    TelaMenu t = new TelaMenu();

    //personagens

    Rex d1 = new Rex();
    Vort d2 = new Vort();
    Bloom t1 = new Bloom();
    Hagnar t2 = new Hagnar();



    public int escolherC(){

        System.out.println("---------------------------------------------");
        System.out.println("ESCOLHA DE PERSONAGEM");
        System.out.println("Escolha qual classe voce quer jogar:");
        System.out.println("1. Curandeiro");
        System.out.println("2. Dano");
        System.out.println("3. Tanque");
        int escrevendo = t.lerint("digite aqui: ");
        System.out.println("---------------------------------------------");

        return escrevendo;

    }

    public int curandeiro(){

        Alquime c1 = new Alquime();
        Lif c2 = new Lif();

        System.out.println("---------------------------------------------");
        System.out.println("CURANDEIRO");
        System.out.println("1. " + c1);
        System.out.println("2. " + c2);
        int escrevendo = t.lerint("Escolha seu Curandeiro: ");
        System.out.println("---------------------------------------------");

        return escrevendo;

    }




}