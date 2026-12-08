package br.edu.ifrs.petbemestar.servico;

import java.util.List;
import org.springframework.stereotype.Service;
import br.edu.ifrs.petbemestar.dao.ClienteDAO;
import br.edu.ifrs.petbemestar.dao.PetDAO;
import br.edu.ifrs.petbemestar.dominio.Cliente;
import br.edu.ifrs.petbemestar.dominio.Pet;
import br.edu.ifrs.petbemestar.dominio.Usuario;


@Service
public class ClienteService{
	
	
	private final ClienteDAO dao;
	private final PetDAO petDAO;
	
	public ClienteService(ClienteDAO dao, PetDAO petDAO) {
		this.dao = dao;
		this.petDAO = petDAO;
	}	
	
	public void salvar(Cliente cliente) {		
		
		Cliente existente = dao.buscarPorTelCliente(cliente.getTel());
		
		 if (existente != null && !existente.getId().equals((cliente).getId())) {
	            throw new RegraDeNegocioException("*Este telefone já é de outro cliente.");
	        }else {
	        	dao.salvar(cliente);	        	
	        } 
		}
	
	public void atualizar(Cliente cliente) {
		Cliente existente = dao.buscarPorTelCliente(cliente.getTel());
		
		 if (existente != null && !existente.getId().equals((cliente).getId())) {
	            throw new RegraDeNegocioException("*Este telefone já é de outro cliente.");
	        }else {
	        	dao.atualizar(cliente);	        	
	        } 
		}
	

	
	public List<Cliente> listarTodos() {
		return dao.listarTodos();
	}
	
	public Cliente buscarPorId(Long id) {
		return dao.buscarPorId(id);
	}
	
	public List<Pet> listarPorCliente(Long id) {
		return petDAO.listarPorCliente(id);
	}
	
	public void remover(Long id) {
		Cliente cliente = dao.buscarPorId(id);
		
		if(!petDAO.listarPorCliente(id).isEmpty()) {
			throw new RegraDeNegocioException("*"+ cliente.getNome() + " existem pets cadastrados, não é possível excluir.");
		}
		
		dao.remover(id);
	}
	
	
	
	
	
	
	
	
}