package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;

public class MomentoLargada extends FaseProva {

	public MomentoLargada(BoletimProva boletim) {
		super(boletim);
	}

	@Override
	public void apresentarPraLargada() throws AtividadeNaoPermitidaException {
	}

	@Override
	public void registrarLargada() throws AtividadeNaoPermitidaException {
		boletim.alteraFase(new Pista(boletim));
	}
}
