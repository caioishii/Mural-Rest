package br.ufscar.dc.dsw.muralrest;

import br.ufscar.dc.dsw.muralrest.domain.entities.Message;
import br.ufscar.dc.dsw.muralrest.domain.entities.User;
import br.ufscar.dc.dsw.muralrest.repositories.MessageRepository;
import br.ufscar.dc.dsw.muralrest.services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class MuralrestApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(MuralrestApplication.class, args);

        var userService = context.getBean(UserService.class);
        var messageRepository = context.getBean(MessageRepository.class);

        if (userService.count() == 0) {
            var admin = userService.registerUser(new User("admin", "admin", "ADMIN"));
            var user = userService.registerUser(new User("user", "user", "USER"));

            var m1 = new Message("admin", "user", "Bem-vindo ao mural");
            m1.setTimestamp(new Date().toString());
            messageRepository.save(m1);

            var m2 = new Message("user", "admin", "Mensagem de teste");
            m2.setTimestamp(new Date().toString());
            messageRepository.save(m2);
        }
    }
}
