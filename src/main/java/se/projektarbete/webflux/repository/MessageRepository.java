package se.projektarbete.webflux.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import se.projektarbete.webflux.model.Message;

// här använder jag ReactiveCrudRepository för att jobba med databasen
@Repository
public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {


}
