package br.ufscar.dc.dsw.muralrest.controllers;

import br.ufscar.dc.dsw.muralrest.domain.dtos.LoginRequestForm;
import br.ufscar.dc.dsw.muralrest.services.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestForm loginRequestForm) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestForm.username(), loginRequestForm.password())
        );
        return ResponseEntity.ok(jwtService.generateToken(loginRequestForm.username()));
    }
}
