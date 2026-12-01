package br.edu.ifrs.petbemestar.servico;

import org.springframework.stereotype.Service;

import br.edu.ifrs.petbemestar.dao.UsuarioDAO;
import br.edu.ifrs.petbemestar.dominio.Usuario;

@Service
public class UsuarioService {

    private final UsuarioDAO dao;

    public UsuarioService(UsuarioDAO dao) {
        this.dao = dao;
    }

    public void cadastrar(Usuario usuario) {
        if (dao.buscarPorNomeUsuario(usuario.getNomeUsuario()) != null) {
            throw new RegraDeNegocioException("Este nome de usuário já está em uso.");
        }
        dao.salvar(usuario);
    }
}