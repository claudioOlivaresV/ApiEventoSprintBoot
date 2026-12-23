package com.gestion.eventos.claudioOlivares.demo.data;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Role;
import com.gestion.eventos.claudioOlivares.demo.api.domain.User;
import com.gestion.eventos.claudioOlivares.demo.repository.RoleRepository;
import com.gestion.eventos.claudioOlivares.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> {
            Role role = new Role();
            role.setName("ROLE_ADMIN");
            return roleRepository.save(role);
        });
        Role userRole = roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role role = new Role();
            role.setName("ROLE_USER");
            return roleRepository.save(role);
        });
        User adminUser = userRepository.findByUsername("admin").orElseGet(() -> {
            User user = new User();
            user.setUsername("admin");
            user.setName("Administrador");
            user.setEmail("admin@example.com");
            user.setPassword(passwordEncoder.encode("admin1234"));
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            roles.add(userRole);
            user.setRoles(roles);
            System.out.println("Usuario admin creado con éxito");
            return userRepository.save(user);
        });
        User userUser = userRepository.findByUsername("user").orElseGet(() -> {
            User user = new User();
            user.setUsername("user");
            user.setName("Usuario");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("user1234"));
            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            user.setRoles(roles);
            System.out.println("Usuario user creado con éxito");
            return userRepository.save(user);
        });



    }
}
