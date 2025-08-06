package br.ifba.edu.aval.model;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;

public abstract class RegraApuradora {

	protected RegraApuradora proxima;
	protected Duration tempoProva;

	public RegraApuradora(RegraApuradora proxima) {
		this.proxima = proxima;
		this.tempoProva = Duration.ZERO;
	}

	public Duration apurar(BoletimProva boletim) throws DNFException, AtividadeNaoPermitidaException {
		proxima.tempoProva = tempoProva;
		return proxima.apurar(boletim);
	}

	public void alteraProxima(RegraApuradora proxima) {
		this.proxima = proxima;
	}
}
