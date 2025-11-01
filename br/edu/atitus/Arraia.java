package br.edu.atitus;

import br.edu.atitus.interfaces.Nadador;
import br.edu.atitus.interfaces.Predador;

public class Arraia extends Peixe implements Nadador, Predador {
    public Arraia(String nome, int idade) {
        super(nome, idade, "salgada");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está nadando em silêncio");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando perto da faixa de areia");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está procurando pequenos peixes");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está se alimentando de pequenos peixes");
    }
}