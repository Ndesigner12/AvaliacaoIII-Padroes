package br.ifba.edu.aval3.state;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.Prisma;

public class Pista extends FaseProva {

	public Pista(BoletimProva boletim) {
		super(boletim);
	}

	@Override
	public void registrar(Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException {
		boletim.passagens.registrarPassagem(prismaID, tempo);
	}

	@Override
	public void registrarLargada() throws AtividadeNaoPermitidaException {
	}

	@Override
	public void registrarChegada(Duration tempo) throws AtividadeNaoPermitidaException {
		boletim.alteraFase(new PosProva(boletim));
		boletim.passagens.registrarPassagem(Prisma.CHEGADA, tempo);
	}

}
