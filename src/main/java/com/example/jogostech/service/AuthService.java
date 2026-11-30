
package com.example.jogostech.service;

import com.example.jogostech.dto.auth.CadastroRequest;
import com.example.jogostech.dto.auth.LoginRequest;
import com.example.jogostech.dto.auth.TokenResponse;
import com.example.jogostech.dto.auth.UsuarioResponse;
import com.example.jogostech.model.Perfil;
import com.example.jogostech.model.Usuario;
import com.example.jogostech.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UsuarioResponse cadastrar(CadastroRequest request) {

        if (usuarioRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username já cadastrado");
        }

        Usuario usuario = new Usuario();

        usuario.setUsername(request.username());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setPerfil(Perfil.COMUM);

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                salvo.getId(),
                salvo.getUsername(),
                salvo.getPerfil()
        );
    }

    public TokenResponse login(LoginRequest request) {

        Usuario usuario = usuarioRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("Usuário ou senha inválidos"));

        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new RuntimeException("Usuário ou senha inválidos");
        }

        String token = jwtService.gerarToken(
                usuario.getUsername(),
                usuario.getPerfil()
        );

        return new TokenResponse(token, "Bearer");
    }
}
