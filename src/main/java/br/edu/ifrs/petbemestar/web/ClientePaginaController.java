package br.edu.ifrs.petbemestar.web;

import br.edu.ifrs.petbemestar.dominio.Cliente;
import br.edu.ifrs.petbemestar.servico.ClienteService;
import br.edu.ifrs.petbemestar.servico.RegraDeNegocioException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ClientePaginaController{
	
	
	private final ClienteService service;
	
	public ClientePaginaController( ClienteService service) {
	this.service = service;
	}
	
	@GetMapping("/paginas/clientes")
	public String listar(Model model) {
    model.addAttribute("clientes", service.listarTodos());
	return "clientes/lista";
	}	
	
	@GetMapping("/paginas/clientes/nova")
	public String formulario(Model model) {
	model.addAttribute("cliente", new Cliente());
	return "clientes/formulario";
	}
	
	@PostMapping("/paginas/clientes/nova")
	public String cadastrar(@Valid @ModelAttribute Cliente cliente, BindingResult resultado) {
		if (resultado.hasErrors()) {
			return "clientes/formulario";
		}
		service.salvar(cliente);
			return "redirect:/paginas/clientes";
	}
	
	@GetMapping("/paginas/clientes/{id}/editar")
	public String edicao(@PathVariable Long id, Model model) {
	model.addAttribute("cliente", service.buscarPorId(id));
	return "clientes/editar";
	}
	
	@PostMapping("/paginas/clientes/editar")
	public String atualizar(@Valid @ModelAttribute Cliente cliente, BindingResult resultado) {
		
		if (resultado.hasErrors()) {
			return "clientes/editar";
			}
			service.atualizar(cliente);
			return "redirect:/paginas/clientes";

	}
	@GetMapping("/paginas/clientes/{id}")
	public String detalhe(@PathVariable Long id, Model model) {
		model.addAttribute("cliente", service.buscarPorId(id));
		model.addAttribute("pets", service.listarPorCliente(id));
		
		return "clientes/detalhe";
	}
	
	@PostMapping("/paginas/clientes/{id}/remover") 
	public String remover(@PathVariable Long id, Model model) {
		try {
			service.remover(id);
			return "redirect:/paginas/clientes";
		} catch(RegraDeNegocioException e) {
			model.addAttribute("cliente", service.buscarPorId(id));
			model.addAttribute("pets", service.listarPorCliente(id));
			model.addAttribute("erro", e.getMessage());
	
			return "clientes/detalhe";
		}		
	}
	

}
