package br.com.aws.SpringBootAws.service;

import br.com.aws.SpringBootAws.Exceptions.UsuarioNaoEncontradoException;
import br.com.aws.SpringBootAws.dto.UsuarioDTO.UsuarioRequest;
import br.com.aws.SpringBootAws.dto.UsuarioDTO.UsuarioResponse;
import br.com.aws.SpringBootAws.model.Usuario;
import br.com.aws.SpringBootAws.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder){
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse criar(UsuarioRequest request){
        Usuario usuario = new Usuario();
        usuario.setId(UUID.randomUUID().toString());
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        repository.save(usuario);
        return toResponse(usuario);
    }

    public UsuarioResponse buscar(String id){
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
    }

    public List<UsuarioResponse> listar(){
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public UsuarioResponse update(String id, UsuarioRequest request){
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        return toResponse(repository.update(usuario));
    }

    public void delete(String id){
        repository.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        repository.delete(id);
    }
    private UsuarioResponse toResponse(Usuario u){
        return new UsuarioResponse(u.getId(), u.getNome(), u.getEmail());
    }
}
