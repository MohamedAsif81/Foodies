package in.bushansirgur.foodiesapi.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.bushansirgur.foodiesapi.io.AuthenticationRequest;
import in.bushansirgur.foodiesapi.io.AuthenticationResponse;
import in.bushansirgur.foodiesapi.service.AppUserDetailsService;
import in.bushansirgur.foodiesapi.util.JwtUtil;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthContoller {
  private final AuthenticationManager authenticationManager;
  private final AppUserDetailsService userDetailsService;
  private final JwtUtil jwtUtil;

  @PostMapping("/login")
  public AuthenticationResponse login(@RequestBody AuthenticationRequest request) {
    authenticationManager
        .authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
    final UserDetails userdetails = userDetailsService.loadUserByUsername(request.getEmail());
    final String jwtToken = jwtUtil.generateToken(userdetails);
    return new AuthenticationResponse(request.getEmail(), jwtToken);
  }
}
