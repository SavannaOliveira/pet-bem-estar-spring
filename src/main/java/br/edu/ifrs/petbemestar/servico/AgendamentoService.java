package br.edu.ifrs.petbemestar.servico;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifrs.petbemestar.dao.AgendamentoDAO;
import br.edu.ifrs.petbemestar.dao.ClienteDAO;
import br.edu.ifrs.petbemestar.dao.PetDAO;
import br.edu.ifrs.petbemestar.dominio.Agendamento;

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
		
		Agendamento existente = dao.buscarPorHoraAgendamento(agendamento.getDataHora());
		
		 if (existente != null && !existente.getId().equals((agendamento).getId())) {
	            throw new RegraDeNegocioException("*Este horário não está disponível.");
	        }else {
	        	dao.salvar(agendamento);	        	
	        } 
		}
	
	
	public void atualizar(Agendamento agendamento) {		
		
		Agendamento existente = dao.buscarPorHoraAgendamento(agendamento.getDataHora());
		
		 if (existente != null && !existente.getId().equals((agendamento).getId())) {
	            throw new RegraDeNegocioException("*Este horário não está disponível.");
	        }else {
	        	dao.atualizar(agendamento);	        	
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
	
	public List<Agendamento> listarPorPet(Long id) {
		return dao.listarPorPet(id);
	}
	
	public void remover(Long id) {
		dao.remover(id);
	}
	
	
}