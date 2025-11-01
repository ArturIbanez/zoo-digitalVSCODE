package br.edu.atitus;

import br.edu.atitus.interfaces.Corredor;
import br.edu.atitus.interfaces.Predador;

public class Iguana extends Reptil implements Corredor, Predador {
    public Iguana(String nome, int idade) {
        super(nome,  idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está quieta");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo rapidamente pela vegetação baixa");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando pequenos mamíferos e insetos");
    }
}