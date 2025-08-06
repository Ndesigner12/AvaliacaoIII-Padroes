package br.ifba.edu.aval3.chain;

import java.time.Duration;
import java.util.List;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.exception.DNFException;
import br.ifba.edu.aval.model.BoletimProva;
import br.ifba.edu.aval.model.RegraApuradora;

public class RegraPrismaOrdem extends RegraApuradora {

	public RegraPrismaOrdem(RegraApuradora proxima) {
		super(proxima);
	}

	@Override
	public Duration apurar(BoletimProva boletim) throws DNFException, AtividadeNaoPermitidaException {
		List<Integer> ordemPrismas = boletim.getOrdemPrismas();

		for (int iCont = 0; iCont < ordemPrismas.size() - 1; iCont++) {
			Duration anterior = boletim.getTempo(ordemPrismas.get(iCont));
			Duration atual = boletim.getTempo(ordemPrismas.get(iCont + 1));
			if (anterior != null && atual != null)
				if (anterior.compareTo(atual) > 0)
					throw new DNFException("Atleta registrou prisma fora da ordem");
		}

		if (proxima != null)
			return super.apurar(boletim);

		return tempoProva;
	}
}
