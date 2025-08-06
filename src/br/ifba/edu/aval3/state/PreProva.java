package br.ifba.edu.aval3.state;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;

public class PreProva extends FaseProva {

	public PreProva(BoletimProva boletim) {
		super(boletim);
	}

	@Override
	public void registrarAtrasoPartida(Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Não pode calcular minutos de atraso");
	}

	@Override
	public Long getMinutosAtraso() throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Não pode calcular minutos de atraso");
	}

	@Override
	public void apresentarPraLargada() throws AtividadeNaoPermitidaException {
		boletim.alteraFase(new MomentoLargada(boletim));
	}
}
