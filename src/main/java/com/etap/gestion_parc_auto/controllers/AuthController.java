package com.etap.gestion_parc_auto.controllers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etap.gestion_parc_auto.dto.JwtResponse;
import com.etap.gestion_parc_auto.dto.LoginRequest;
import com.etap.gestion_parc_auto.dto.SignupRequest;
import com.etap.gestion_parc_auto.models.Utilisateur;
import com.etap.gestion_parc_auto.models.enums.Role;
import com.etap.gestion_parc_auto.repositories.UtilisateurRepository;
import com.etap.gestion_parc_auto.security.JwtUtils;
import com.etap.gestion_parc_auto.security.UserDetailsImpl;
import com.etap.gestion_parc_auto.services.UtilisateurService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UtilisateurService utilisateurService;

    // ✅ Inscription (signup)
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findByLogin(request.getLogin())
                .orElseThrow(() -> new RuntimeException("Aucun utilisateur avec cet email"));

        if (utilisateur.getRole() == Role.ADMINISTRATEUR) {
            throw new RuntimeException("❌ L’administrateur ne peut pas s’inscrire via ce formulaire.");
        }

        if (utilisateur.isInscriptionComplete()) {
            return ResponseEntity.badRequest().body(Map.of("message", "❌ Ce compte est déjà activé."));
        }

        utilisateur.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        utilisateur.setInscriptionComplete(true);
        utilisateurRepository.save(utilisateur);

        return ResponseEntity.ok(Map.of("message", "✅ Inscription réussie. Vous pouvez maintenant vous connecter."));
    }

    // ✅ Connexion (sign-in)
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getLogin(), request.getMotDePasse()));

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        String token = jwtUtils.generateJwtToken(userDetails.getUsername());


        Utilisateur utilisateur = utilisateurRepository.findByLogin(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        return ResponseEntity.ok(new JwtResponse(token, utilisateur.getLogin(), utilisateur.getRole()));
    }

        @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@RequestBody Map<String, String> body) {
        String login = body.get("login");
        utilisateurService.envoyerLienResetMotDePasse(login); // simulate
        return ResponseEntity.ok(Map.of("message", "📩 Lien de réinitialisation envoyé si l'email existe."));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@RequestBody Map<String, String> body) {
        String login = body.get("login");
        String nouveauMotDePasse = body.get("nouveauMotDePasse");
        utilisateurService.reinitialiserMotDePasse(login, nouveauMotDePasse);
        return ResponseEntity.ok(Map.of("message", "🔐 Mot de passe réinitialisé avec succès."));
    }

}
