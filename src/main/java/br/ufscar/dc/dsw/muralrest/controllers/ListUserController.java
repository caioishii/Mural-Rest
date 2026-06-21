package br.ufscar.dc.dsw.muralrest.controllers;

import br.ufscar.dc.dsw.muralrest.domain.dtos.UserListForm;
import br.ufscar.dc.dsw.muralrest.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class ListUserController {

    private final UserService userService;

    public ListUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserListForm>> listAll() {
        return ResponseEntity.ok(userService.listAllUsers());
    }
}
