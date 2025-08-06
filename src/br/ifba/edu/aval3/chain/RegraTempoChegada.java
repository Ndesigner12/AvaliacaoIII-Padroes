package br.ifba.edu.aval3.chain;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.Prisma;
import br.ifba.edu.aval.model.RegraApuradora;

public class RegraTempoChegada extends RegraApuradora {

	public RegraTempoChegada(RegraApuradora proxima) {
		super(proxima);
	}

	@Override
	public Duration apurar(BoletimProva boletim) throws DNFException, AtividadeNaoPermitidaException {
		this.tempoProva = boletim.getTempo(Prisma.CHEGADA);

		if (tempoProva == null)
			throw new DNFException("Atleta não registrou chegada");

		if (proxima != null) {
			return super.apurar(boletim);
		}

		return tempoProva;
	}

}
