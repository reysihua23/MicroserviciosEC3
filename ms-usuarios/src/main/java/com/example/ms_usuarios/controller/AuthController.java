package com.example.ms_usuarios.controller;

import com.example.ms_usuarios.model.dto.LoginRequest;
import com.example.ms_usuarios.model.dto.LoginResponse;
import com.example.ms_usuarios.model.dto.RegistroRequest;
import com.example.ms_usuarios.model.Usuario;
import com.example.ms_usuarios.service.JwtService;
import com.example.ms_usuarios.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            Usuario usuario = usuarioService.findByUsername(request.getUsername());
            String token = jwtService.generateToken(usuario.getUsername(), usuario.getRoles());

            return ResponseEntity.ok(new LoginResponse(token, usuario.getUsername()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody RegistroRequest request) {
        try {
            Usuario usuario = usuarioService.registrar(request);
            String token = jwtService.generateToken(usuario.getUsername(), usuario.getRoles());
            return ResponseEntity.ok(new LoginResponse(token, usuario.getUsername()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}