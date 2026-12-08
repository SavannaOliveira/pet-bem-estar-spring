package br.edu.ifrs.petbemestar.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.edu.ifrs.petbemestar.servico.FaturamentoService;


@Controller
public class FaturamentoPaginaController{
	
	
	private FaturamentoService service;
	
	public FaturamentoPaginaController(FaturamentoService service) {
		this.service = service;
	}
	
	@GetMapping("/paginas/faturamento")
	public String faturamento(Model model) {
	    model.addAttribute("faturamento", service.faturamentoMensal());
	    return "faturamento/mensal";
	}
}