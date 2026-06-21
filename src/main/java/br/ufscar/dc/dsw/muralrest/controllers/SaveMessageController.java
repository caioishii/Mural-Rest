package br.ufscar.dc.dsw.muralrest.controllers;

import br.ufscar.dc.dsw.muralrest.domain.dtos.ListedMessageForm;
import br.ufscar.dc.dsw.muralrest.domain.dtos.SendMessageForm;
import br.ufscar.dc.dsw.muralrest.services.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mensagens")
public class SaveMessageController {

    private final MessageService messageService;

    public SaveMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<ListedMessageForm> save(@RequestBody @Valid SendMessageForm sendMessageForm) {
        return ResponseEntity.ok(messageService.save(sendMessageForm));
    }
}
