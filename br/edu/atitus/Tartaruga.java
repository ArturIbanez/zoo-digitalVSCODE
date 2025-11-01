package br.edu.atitus;

import br.edu.atitus.interfaces.Corredor;
import br.edu.atitus.interfaces.Predador;

public class Tartaruga extends Reptil implements Corredor, Predador {
    public Tartaruga(String nome, int idade) {
        super(nome,  idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grunhindo");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está caminhando lentamente");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está procurando pequenas plantas e algas marinhas");
    }
}