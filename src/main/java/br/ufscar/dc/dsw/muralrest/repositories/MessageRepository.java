package br.ufscar.dc.dsw.muralrest.repositories;

import br.ufscar.dc.dsw.muralrest.domain.entities.Message;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends CrudRepository<Message, Long> {

    @Query("SELECT m FROM Message m ORDER BY m.id DESC")
    List<Message> findAllOrderedByIdDesc();
}
