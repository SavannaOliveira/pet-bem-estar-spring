package br.edu.ifrs.petbemestar.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifrs.petbemestar.dominio.Faturamento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class FaturamentoDAOJPA implements FaturamentoDAO{
	
	
	@PersistenceContext
	private EntityManager em;
	
	
    @Override
    public List<Faturamento> faturamentoMensal() {
        String jpql = "SELECT NEW br.edu.ifrs.petbemestar.dominio.Faturamento(" +
                      "YEAR(a.dataHora), MONTH(a.dataHora), COUNT(a), SUM(a.valor)) " +
                      "FROM Agendamento a " +
                      "GROUP BY YEAR(a.dataHora), MONTH(a.dataHora) " +
                      "ORDER BY YEAR(a.dataHora), MONTH(a.dataHora)";

        return em.createQuery(jpql, Faturamento.class).getResultList();
    }

	
	
}

