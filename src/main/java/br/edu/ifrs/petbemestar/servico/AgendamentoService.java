package br.edu.ifrs.petbemestar.servico;

import java.time.DayOfWeek;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifrs.petbemestar.dao.AgendamentoDAO;
import br.edu.ifrs.petbemestar.dao.ClienteDAO;
import br.edu.ifrs.petbemestar.dao.PetDAO;
import br.edu.ifrs.petbemestar.dominio.Agendamento;
import br.edu.ifrs.petbemestar.dominio.SituacaoAgendamento;

@Service
public class AgendamentoService{
	
	private final AgendamentoDAO dao;
	
	private final ClienteDAO clienteDAO;
	private final PetDAO petDAO;
	
	public AgendamentoService(AgendamentoDAO dao,ClienteDAO clienteDAO,PetDAO petDAO ) {
		
		this.dao = dao;
		this.clienteDAO = clienteDAO;
		this.petDAO = petDAO;
	
		
	}
	
	public void salvar(Agendamento agendamento) {
	    validar(agendamento);
	    dao.salvar(agendamento);
	}

	public void atualizar(Agendamento agendamento) {
	    validar(agendamento);
	    dao.atualizar(agendamento);
	}

	private void validar(Agendamento agendamento) {

	
	    DayOfWeek dia = agendamento.getDataHora().getDayOfWeek();
	    if (dia != DayOfWeek.TUESDAY && dia != DayOfWeek.THURSDAY && dia != DayOfWeek.SATURDAY) {
	        throw new RegraDeNegocioException("Consulta só pode ser marcada às terças, quintas e sábados.");
	    }

	  
	    Agendamento existente = dao.buscarPorHoraAgendamento(agendamento.getDataHora());

	    if (existente != null
	        && !existente.getId().equals(agendamento.getId())
	        && existente.getSituacao() != SituacaoAgendamento.DESMARCADO) {
	        throw new RegraDeNegocioException("Este horário não está disponível.");
	    }
	}

	public List<Agendamento> listarTodos() {
		return dao.listarTodos();
	}
	
	public Agendamento buscarPorId(Long id) {
		return dao.buscarPorId(id);
	}
	
	public List<Agendamento> listarPorCliente(Long id) {
		return dao.listarPorCliente(id);
	}
	
	public List<Agendamento> listarPorPet(Long petId) {
		return dao.listarPorPet(petId);
	}
	
	public void remover(Long id) {
		dao.remover(id);
	}


	
	
}