package br.edu.ifrs.petbemestar.web;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


import br.edu.ifrs.petbemestar.dao.PetDAO;
import br.edu.ifrs.petbemestar.dominio.Agendamento;
import br.edu.ifrs.petbemestar.dominio.Cliente;
import br.edu.ifrs.petbemestar.dominio.Pet;
import br.edu.ifrs.petbemestar.servico.AgendamentoService;
import br.edu.ifrs.petbemestar.servico.ClienteService;
import br.edu.ifrs.petbemestar.servico.RegraDeNegocioException;
import jakarta.validation.Valid;



 
@Controller 
public class AgendamentoPaginaController { 
 
    private final AgendamentoService service; 
    private final ClienteService clienteService; 
    private final PetDAO petDAO; 
 

    public AgendamentoPaginaController(AgendamentoService agendamentoService, ClienteService clienteService, PetDAO petDAO) { 
        this.service = agendamentoService; 
        this.clienteService = clienteService; 
        this.petDAO = petDAO; 
    } 
    
	@GetMapping("/paginas/agendamentos")
	public String listar(Model model) {
    model.addAttribute("agendamentos", service.listarTodos());
	return "agendamentos/lista";
	}	
 
    @GetMapping("/paginas/agendamentos/nova") 
    public String exibirFormulario(Model model) { 
        Agendamento agendamento = new Agendamento(); 
        agendamento.setCliente(new Cliente()); 
        agendamento.setPet(new Pet()); 
 
        model.addAttribute("agendamento", agendamento); 
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("pets", petDAO.listarTodos());
        return "agendamentos/formulario"; 
    } 
 
    @PostMapping("/paginas/agendamentos/nova")
    public String salvar(@Valid @ModelAttribute Agendamento agendamento, BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            model.addAttribute("clientes", clienteService.listarTodos());
            model.addAttribute("pets", petDAO.listarTodos());
            return "agendamentos/formulario";
        }
        try {
            service.salvar(agendamento);
            return "redirect:/paginas/agendamentos";
        } catch (RegraDeNegocioException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("clientes", clienteService.listarTodos());
            model.addAttribute("pets", petDAO.listarTodos());
            return "agendamentos/formulario";
        }
    }

    
	@GetMapping("/paginas/agendamentos/{id}/editar")
	public String edicao(@PathVariable Long id, Model model) {
        Agendamento agendamento = service.buscarPorId(id); 
    
        model.addAttribute("agendamento", agendamento); 
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("pets", petDAO.listarTodos());
        return "agendamentos/editar"; 
	}
    
	@PostMapping("/paginas/agendamentos/editar")
	public String atualizar(@Valid @ModelAttribute Agendamento agendamento, BindingResult resultado, Model model) {
	    if (resultado.hasErrors()) {
	        model.addAttribute("clientes", clienteService.listarTodos());
	        model.addAttribute("pets", petDAO.listarTodos());
	        return "agendamentos/editar";
	    }
	    try {
	        service.atualizar(agendamento);
	        return "redirect:/paginas/agendamentos";
	    } catch (RegraDeNegocioException e) {
	        model.addAttribute("erro", e.getMessage());
	        model.addAttribute("clientes", clienteService.listarTodos());
	        model.addAttribute("pets", petDAO.listarTodos());
	        return "agendamentos/editar"; 
	    }
	}

	@GetMapping("/paginas/pets/{id}/agendamentos")
	public String agendamentosDoPet(@PathVariable Long id, Model model) {
	    Pet pet = petDAO.buscarPorId(id);
	    model.addAttribute("pet", pet);
	    model.addAttribute("agendamentos", service.listarPorPet(id));
	    return "agendamentos/lista";
	}
	
	@PostMapping("/paginas/agendamentos/{id}/remover") 
	public String remover(@PathVariable Long id, Model model) {
		try {
			service.remover(id);
			return "redirect:/paginas/agendamentos";
		} catch(RegraDeNegocioException e) {
			model.addAttribute("cliente", service.buscarPorId(id));
			model.addAttribute("pets", service.listarPorCliente(id));
			model.addAttribute("erro", e.getMessage());
	
			return "agendamentos/detalhe";
		}		
	}



    
    
} 