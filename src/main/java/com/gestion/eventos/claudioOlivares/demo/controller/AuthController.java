package com.gestion.eventos.claudioOlivares.demo.controller;

import com.gestion.eventos.claudioOlivares.demo.api.domain.JwtAuthResponseDto;
import com.gestion.eventos.claudioOlivares.demo.api.domain.Role;
import com.gestion.eventos.claudioOlivares.demo.api.domain.User;
import com.gestion.eventos.claudioOlivares.demo.dto.LoginDTO;
import com.gestion.eventos.claudioOlivares.demo.dto.RegisterDto;
import com.gestion.eventos.claudioOlivares.demo.mapper.UserMapper;
import com.gestion.eventos.claudioOlivares.demo.repository.UserRepository;
import com.gestion.eventos.claudioOlivares.demo.security.jwt.JwtGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtGenerator jwtGenerator;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponseDto> login(@RequestBody LoginDTO loginDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDTO.getUsername(),
                        loginDTO.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtGenerator.generateToken(authentication);
        return ResponseEntity.ok(new JwtAuthResponseDto(token));
    }
    @PostMapping("/register")
    public ResponseEntity<String> reginsterUser(@RequestBody  RegisterDto registerDto) {
        if(userRepository.existsByUsername(registerDto.getUsername())) {
            return  new ResponseEntity<>("Nombre de usuario ya existe", HttpStatus.BAD_REQUEST);
        }
        if(userRepository.existsByEmail(registerDto.getEmail())) {
            return  new ResponseEntity<>("Correo electrónico ya existe", HttpStatus.BAD_REQUEST);
        }

        User user = userMapper.registerDtoToUser(registerDto);
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));


        userRepository.save(user);
        return ResponseEntity.ok("Usuario registrado exitosamente");
    }

}
