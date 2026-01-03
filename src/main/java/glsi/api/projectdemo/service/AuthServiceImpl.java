package glsi.api.projectdemo.service;

import glsi.api.projectdemo.dto.AuthDTO;
import glsi.api.projectdemo.dto.LoginDTO;
import glsi.api.projectdemo.dto.RegisterDTo;
import glsi.api.projectdemo.model.User;
import glsi.api.projectdemo.repository.UserRepository;
import glsi.api.projectdemo.security.Jwtutil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AuthServiceImpl {

    private final UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private Jwtutil jwtUtil;

    public AuthDTO register(RegisterDTo request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername());

        return new AuthDTO(token, user.getPassword(), user.getEmail());
    }

    public AuthDTO login(LoginDTO request) {

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("username not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw  new RuntimeException("password not match");
        }

        String token = jwtUtil.generateToken(user.getUsername());

        return new AuthDTO(token, user.getPassword(), user.getEmail());

    }

}
