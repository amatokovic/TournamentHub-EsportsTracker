package hr.tvz.tourneyhub.tourneyhubapp.controller;

import hr.tvz.tourneyhub.tourneyhubapp.dto.JwtResponse;
import hr.tvz.tourneyhub.tourneyhubapp.dto.LoginRequest;
import hr.tvz.tourneyhub.tourneyhubapp.security.JwtTokenProvider;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword())
        );
        if (authentication.isAuthenticated()) {
            return JwtResponse.builder()
                    .accessToken(jwtTokenProvider.generateToken(authentication))
                    .build();
        } else {
            throw new UsernameNotFoundException("Neispravni podaci za prijavu!");
        }
    }
}
