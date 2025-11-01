package br.edu.atitus;

import br.edu.atitus.interfaces.Corredor;
import br.edu.atitus.interfaces.Predador;

public class Tigre extends Mamifero implements Corredor, Predador {
    public Tigre(String nome, int idade) {
        super(nome, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está rosnando");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo atrás de sua caça");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando de maneira sigilosa na floresta fechada");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está se alimentando de sua caça");
    }
}