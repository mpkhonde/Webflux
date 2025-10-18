package se.projektarbete.webflux.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.webflux.model.Message;
import se.projektarbete.webflux.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository repository;

    @Autowired
    public MessageService(MessageRepository repository) {
        this.repository = repository; // kopplar ihop service med repository
    }

    public Flux<Message> getAllMessages() {
        return repository.findAll(); // hämtar alla meddelanden
    }

    public Mono<Message> getMessageById(Long id) {
        return repository.findById(id); // hämtar ett meddelande med id
    }

    public Mono<Message> createMessage(Message message) {
        return repository.save(message); // sparar nytt meddelande
    }

    public Mono<Void> deleteMessage(Long id) {
        return repository.deleteById(id); // tar bort meddelande med id
    }
}
