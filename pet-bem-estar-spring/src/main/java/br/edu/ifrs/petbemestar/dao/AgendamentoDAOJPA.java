package br.edu.ifrs.petbemestar.dao;

import java.time.LocalDateTime;


import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifrs.petbemestar.dominio.Agendamento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public class AgendamentoDAOJPA implements AgendamentoDAO{
	
	
	
	@PersistenceContext
	private EntityManager em;
	
	@Override
	public void salvar(Agendamento agendamento) {
		em.persist(agendamento);
		}
	
	@Override
	public void atualizar(Agendamento agendamento) {
		em.merge(agendamento);
		}
	
	@Override
	public void remover(Long id) {
		Agendamento agendamento = em.find(Agendamento.class, id);
		if (agendamento != null) {
		em.remove(agendamento);
		}
		}
	
	
	@Override
	public Agendamento buscarPorId(Long id) {
		return em.find(Agendamento.class, id);
		}
	
	@Override
	public List<Agendamento> listarTodos() {
		return em
		.createQuery("SELECT s FROM Agendamento s ORDER BY s.dataHora DESC", Agendamento.class)
		.getResultList();
		}
	


    @Override
    public List<Agendamento> listarPorCliente(Long clienteId) { 
    	return em.createQuery("SELECT s from Agendamento s "
    			+ "where s.cliente.id = :clienteId order by s.nome",
    			Agendamento.class)
    			.setParameter("clienteId", clienteId)
    			.getResultList();
    }
    
    @Override
    public List<Agendamento> listarPorPet(Long petId) {
        return em.createQuery("SELECT a FROM Agendamento a WHERE a.pet.id = :petId ORDER BY a.dataHora DESC", Agendamento.class)
                 .setParameter("petId", petId)
                 .getResultList();
    }

    @Override
    public Agendamento buscarPorHoraAgendamento(LocalDateTime dataHora) {
        List<Agendamento> agendamentos = em
            .createQuery("SELECT u FROM Agendamento u WHERE u.dataHora = :dataHora", Agendamento.class)
            .setParameter("dataHora", dataHora)
            .getResultList();
        if (agendamentos.isEmpty()) {
            return null;
        }
        return agendamentos.get(0);
    }
    	
	
	
	
}