package br.edu.atitus;

import br.edu.atitus.interfaces.Nadador;

public class Salmao extends Peixe implements Nadador{
    public Salmao(String nome, int idade) {
        super(nome, idade, "Doce");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está borbulhando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo algas");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando em cardume");
    }
    
}
