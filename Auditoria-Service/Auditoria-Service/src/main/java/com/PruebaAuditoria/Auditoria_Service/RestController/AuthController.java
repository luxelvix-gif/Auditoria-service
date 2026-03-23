package com.PruebaAuditoria.Auditoria_Service.RestController;

import com.PruebaAuditoria.Auditoria_Service.Configuration.DTO.LoginDTO;
import com.PruebaAuditoria.Auditoria_Service.Service.JwtUtil;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil JwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getCorreo(), loginDto.getPassword()));

        User user = (User) auth.getPrincipal();
        String token = JwtUtil.generateToken(user.getUsername(), user.getAuthorities().iterator().next().getAuthority());

            return ResponseEntity.ok(Map.of("token", token));
    }
}