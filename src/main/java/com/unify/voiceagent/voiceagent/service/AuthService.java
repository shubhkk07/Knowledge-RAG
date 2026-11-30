package com.unify.voiceagent.voiceagent.service;

import com.unify.voiceagent.voiceagent.config.utils.ApiResponse;
import com.unify.voiceagent.voiceagent.entity.Users;
import com.unify.voiceagent.voiceagent.entity.dto.LoginDto;
import com.unify.voiceagent.voiceagent.entity.dto.SignUpDto;
import com.unify.voiceagent.voiceagent.repository.UsersRepository;
import com.unify.voiceagent.voiceagent.security.util.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public ApiResponse<?> login(LoginDto loginDto){

        String username = loginDto.getUsername();
        String password = loginDto.getPassword();

        if(username == null && password == null){
            throw new RuntimeException("Please  provide username and password");
        }

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username,password));

        if(!authentication.isAuthenticated()){
            throw new RuntimeException("Something went wrong");
        }

        Users user = (Users) authentication.getPrincipal();

        String token =  authUtils.generateToken(user);

        Map<String,Object> map = new HashMap<>();

        map.put("token", token);
        map.put("userId", user.getId());
        map.put("username", user.getUsername());

        return ApiResponse.success("Logged in successfully",map);
    }


    public ApiResponse<?> signUp(SignUpDto data){

        String userName = data.getUsername();

        boolean check = usersRepository.existsByUsername(userName);

        if(check){
            throw new RuntimeException("User already exists in the system");
        }

        Users user = Users.builder()
                .name(data.getName())
                .username(data.getUsername())
                .password(passwordEncoder.encode(data.getPassword()))
                .build();

        Users savedUser = usersRepository.save(user);
        return ApiResponse.success("Sign up successfully",savedUser);
    }

}
