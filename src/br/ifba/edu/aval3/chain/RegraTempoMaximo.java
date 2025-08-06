package br.ifba.edu.aval3.chain;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.RegraApuradora;

public class RegraTempoMaximo extends RegraApuradora {

	private Duration tempoMaximo;

	public RegraTempoMaximo(RegraApuradora proxima, Duration tempoMaximoProva) {
		super(proxima);
		this.tempoMaximo = tempoMaximoProva;
	}

	@Override
	public Duration apurar(BoletimProva boletim) throws DNFException, AtividadeNaoPermitidaException {
		if (tempoProva.compareTo(this.tempoMaximo) > 0)
			throw new DNFException("O atleta finalizou a prova, após o tempo limite");

		if (proxima != null) {
			return super.apurar(boletim);
		}

		return Duration.ZERO;
	}

}
