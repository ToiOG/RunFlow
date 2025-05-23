package br.com.ifspsmp.runflow;

import br.com.ifspsmp.runflow.blocos.Bloco;

public class Seta {
	Bloco inicio;
	Bloco proximo;
	
	public void setInicio(Bloco inicio) {
		this.inicio = inicio;
	}
	public Bloco getInicio() {
		return inicio;
	}
	public void setProximo(Bloco proximo) {
		this.proximo = proximo;
	}
	public Bloco getProximo() {
		return proximo;
	}
}
