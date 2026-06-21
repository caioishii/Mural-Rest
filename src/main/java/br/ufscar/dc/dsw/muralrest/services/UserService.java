package br.ufscar.dc.dsw.muralrest.services;

import br.ufscar.dc.dsw.muralrest.domain.dtos.UserListForm;
import br.ufscar.dc.dsw.muralrest.domain.entities.User;
import br.ufscar.dc.dsw.muralrest.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public long count() {
        return userRepository.count();
    }

    public List<UserListForm> listAllUsers() {
        List<UserListForm> userListForms = new ArrayList<>();
        userRepository.findAll().forEach(u -> {
            var form = new UserListForm();
            form.setId(u.getId());
            form.setUsername(u.getUsername());
            form.setRole(u.getRole());
            userListForms.add(form);
        });
        return userListForms;
    }
}
