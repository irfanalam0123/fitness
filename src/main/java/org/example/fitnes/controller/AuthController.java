package org.example.fitnes.controller;
import lombok.RequiredArgsConstructor;
import org.example.fitnes.dto.LogiinResponse;
import org.example.fitnes.dto.LoginRequest;
import org.example.fitnes.dto.RegisterRequest;
import org.example.fitnes.dto.UserResponse;
import org.example.fitnes.model.User;
import org.example.fitnes.repository.UserRepository;
import org.example.fitnes.security.JwtUtils;
import org.example.fitnes.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor   // only final are useed the lampboo
public class AuthController {
    private final UserService userService;
    private  final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
      private final  JwtUtils jwtUtils;




    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok( userService.register(registerRequest));
    }



    @PostMapping("/login")
    public ResponseEntity<LogiinResponse> login(@RequestBody LoginRequest loginRequest){

        try {

            User user=userService.authenticated(loginRequest);
            String token=jwtUtils.generateToken(user.getId(),user.getRole().name());

            return  ResponseEntity.ok(new LogiinResponse(token,userService.mapToResponse(user)
            ));


        }catch (AuthenticationException e){
            e.printStackTrace();
            return ResponseEntity.status(401).build();
        }



    }


}
