package br.edu.ifrs.petbemestar.servico;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifrs.petbemestar.dao.FaturamentoDAO;
import br.edu.ifrs.petbemestar.dominio.Faturamento;


@Service
public class FaturamentoService{


	private final FaturamentoDAO dao;

	public FaturamentoService(FaturamentoDAO dao) {
		this.dao = dao;
	}

	
		public List<Faturamento> faturamentoMensal() {
		return dao.faturamentoMensal();
	}


}