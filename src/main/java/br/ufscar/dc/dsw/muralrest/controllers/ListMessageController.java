package br.ufscar.dc.dsw.muralrest.controllers;

import br.ufscar.dc.dsw.muralrest.domain.dtos.ListedMessageForm;
import br.ufscar.dc.dsw.muralrest.services.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/mensagens")
public class ListMessageController {

    private final MessageService messageService;

    public ListMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping
    public ResponseEntity<List<ListedMessageForm>> list() {
        return ResponseEntity.ok(messageService.listMessages());
    }
}
