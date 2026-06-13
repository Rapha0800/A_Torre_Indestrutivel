package Entidade;

public abstract class Entidade {

    private String nome;
    private int vida;
    private int nivel;


    public Entidade(String nome, int vida, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = nivel;
    }


    //GETTERS
    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }

    //SETERS
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }


    @Override
    public String toString() {
        return "nome='" + nome + '\'' + ", vida=" + vida + ", nivel=" + nivel ;
    }

}
