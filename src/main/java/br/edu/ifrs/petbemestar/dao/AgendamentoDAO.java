package br.edu.ifrs.petbemestar.dao;

import java.time.LocalDateTime;

import java.util.List;


import br.edu.ifrs.petbemestar.dominio.Agendamento;


public interface AgendamentoDAO{
	void salvar(Agendamento agendamento);
	Agendamento buscarPorId(Long id);
	List<Agendamento> listarTodos();
	List<Agendamento> listarPorCliente(Long clienteId);
	List<Agendamento> listarPorPet(Long petId);
	Agendamento buscarPorHoraAgendamento(LocalDateTime dataHora);
	void atualizar(Agendamento agendamento);
	void remover(Long id);
	

}