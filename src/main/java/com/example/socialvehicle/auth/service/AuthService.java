package com.example.socialvehicle.auth.service;
import com.example.socialvehicle.auth.dto.request.LoginRequest;
import com.example.socialvehicle.auth.dto.response.LoginResponse;
import com.example.socialvehicle.config.security.jwt.service.JWTService;
import com.example.socialvehicle.usuario.model.Usuario;
import com.example.socialvehicle.usuario.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    // Autenticador
    public LoginResponse autenticar(LoginRequest loginRequest) {
        Usuario usuario = usuarioRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas - USER"));

        if (!passwordEncoder.matches(loginRequest.getSenha(), usuario.getSenhaHash())) {
            throw new RuntimeException("Credenciais inválidas - SENHA");
        }
        String token = jwtService.gerarToken(usuario.getEmail(), usuario.getId());
        return new LoginResponse(token);
    }

}
