package br.com.login_user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.com.login_user.model.Usuario;
import br.com.login_user.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Lista todos os usuários
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // Busca por ID
    public Optional<Usuario> buscarPorID(Long id) {
        return usuarioRepository.findById(id);
    }

    // Busca por Email
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // Salvar usuario
    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // Atualizar usuário
     public Usuario atualizar(Long id, Usuario usuarioAtualizado) {
        return usuarioRepository.findById(id)
            .map(usuario -> {
                usuario.setNome(usuarioAtualizado.getNome());
                usuario.setEmail(usuarioAtualizado.getEmail());
                usuario.setTelefone(usuarioAtualizado.getTelefone());
                return usuarioRepository.save(usuario);
            })
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));
    }


    public void deletar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
