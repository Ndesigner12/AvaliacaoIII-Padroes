package br.ifba.edu.aval3.state;

import java.time.Duration;

import br.ifba.edu.aval.exception.AtividadeNaoPermitidaException;
import br.ifba.edu.aval.model.BoletimProva;

public abstract class FaseProva {
	
	protected BoletimProva boletim;
	
	public FaseProva(BoletimProva boletim) {
		this.boletim = boletim;
	}
	
	public void registrar(Integer prismaID, Duration tempo) throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Não pode registrar prisma");
	}

	public void registrarAtrasoPartida(Long minutoPartidaEfetivo) throws AtividadeNaoPermitidaException {
		boletim.minutoPartidaEfetivo = minutoPartidaEfetivo;
	}

	public Long getMinutosAtraso() throws AtividadeNaoPermitidaException {
		return boletim.minutoPartidaEfetivo - boletim.minutoPartidaPrevisto;
	}
	
	public void apresentarPraLargada() throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Fase não permite se apresentar pra largada.");
	}
	
	public void registrarLargada() throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Fase não permite largar.");
	}

	public void registrarChegada(Duration tempo) throws AtividadeNaoPermitidaException {
		throw new AtividadeNaoPermitidaException("Fase não permite registro de chegada.");
	}
}
