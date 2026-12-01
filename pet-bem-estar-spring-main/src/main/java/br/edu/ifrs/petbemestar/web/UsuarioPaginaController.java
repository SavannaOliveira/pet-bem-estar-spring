package br.edu.ifrs.petbemestar.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifrs.petbemestar.dominio.Usuario;
import br.edu.ifrs.petbemestar.servico.RegraDeNegocioException;
import br.edu.ifrs.petbemestar.servico.UsuarioService;
import jakarta.validation.Valid;

@Controller
public class UsuarioPaginaController {

    private final UsuarioService service;

    public UsuarioPaginaController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/cadastro")
    public String formularioDeCadastro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrar(@Valid @ModelAttribute Usuario usuario, BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            return "usuarios/cadastro";
        }
        try {
            service.cadastrar(usuario);
            return "redirect:/paginas/clientes";
        } catch (RegraDeNegocioException e) {
            model.addAttribute("erro", e.getMessage());
            return "usuarios/cadastro";
        }
    }
}