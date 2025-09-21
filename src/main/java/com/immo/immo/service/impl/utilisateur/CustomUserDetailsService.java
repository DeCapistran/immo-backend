package com.immo.immo.service.impl.utilisateur;

import com.immo.immo.modele.utilisateur.Utilisateur;
import com.immo.immo.repository.utilisateur.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Utilisateur u = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable: " + email));

        return User.withUsername(u.getEmail())
                .password(u.getMotDePasseHash())  // ⚠️ hash BCrypt en base
                .roles(u.getRole().name())        // ton enum RoleUtilisateur
                .build();
    }
}
