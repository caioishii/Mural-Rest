package br.ufscar.dc.dsw.muralrest.services;

import br.ufscar.dc.dsw.muralrest.domain.dtos.ListedMessageForm;
import br.ufscar.dc.dsw.muralrest.domain.dtos.SendMessageForm;
import br.ufscar.dc.dsw.muralrest.domain.entities.Message;
import br.ufscar.dc.dsw.muralrest.repositories.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public List<ListedMessageForm> listMessages() {
        return messageRepository.findAllOrderedByIdDesc().stream()
                .map(this::toForm)
                .toList();
    }

    public ListedMessageForm save(SendMessageForm sendMessageForm) {
        var message = new Message();
        message.setFrom(sendMessageForm.getFrom());
        message.setTo(sendMessageForm.getTo());
        message.setMessage(sendMessageForm.getMessage());
        message.setTimestamp(new Date().toString());

        message = messageRepository.save(message);

        return toForm(message);
    }

    private ListedMessageForm toForm(Message message) {
        var form = new ListedMessageForm();
        form.setId(message.getId());
        form.setFrom(message.getFrom());
        form.setTo(message.getTo());
        form.setMessage(message.getMessage());
        form.setTimestamp(message.getTimestamp());
        return form;
    }
}
