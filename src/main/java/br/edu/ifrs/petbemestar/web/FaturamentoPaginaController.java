package br.edu.ifrs.petbemestar.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.edu.ifrs.petbemestar.dominio.Usuario;
import br.edu.ifrs.petbemestar.servico.FaturamentoService;
import br.edu.ifrs.petbemestar.servico.UsuarioService;
import jakarta.servlet.http.HttpSession;

@Controller
public class FaturamentoPaginaController {

    private FaturamentoService service;
    private UsuarioService usuarioService;

    public FaturamentoPaginaController(FaturamentoService service, UsuarioService usuarioService) {
        this.service = service;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/paginas/faturamento")
    public String faturamento(Model model, HttpSession session) {
        Usuario logado = (Usuario) session.getAttribute("usuarioLogado");

        if (!usuarioService.isAdmin(logado)) {
            return "redirect:/paginas/pets";
        }

        model.addAttribute("faturamento", service.faturamentoMensal());
        return "faturamento/mensal";
    }
}

