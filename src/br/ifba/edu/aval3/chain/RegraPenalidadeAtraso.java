package br.ifba.edu.aval3.chain;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.RegraApuradora;

public class RegraPenalidadeAtraso extends RegraApuradora {

	public RegraPenalidadeAtraso(RegraApuradora proxima) {
		super(proxima);
	}

	@Override
	public Duration apurar(BoletimProva boletim) throws DNFException, AtividadeNaoPermitidaException {
		tempoProva = tempoProva.plus(Duration.ofMinutes(boletim.getMinutosAtraso()));

		if (proxima != null)
			return super.apurar(boletim);

		return tempoProva;
	}
}
