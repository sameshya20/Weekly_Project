package com.nutritrack.service;
import com.nutritrack.entity.AppUser; import com.nutritrack.repository.UserRepository; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service public class AccountService {private final UserRepository users;private final PasswordEncoder encoder; public AccountService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public AppUser register(String name,String email,String password){if(users.existsByEmail(email.trim().toLowerCase()))throw new IllegalArgumentException("An account with this email already exists.");AppUser u=new AppUser();u.setName(name.trim());u.setEmail(email);u.setPassword(encoder.encode(password));return users.save(u);}
 public AppUser byEmail(String email){return users.findByEmail(email).orElseThrow();}
}
