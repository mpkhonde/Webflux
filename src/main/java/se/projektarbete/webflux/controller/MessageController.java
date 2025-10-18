package se.projektarbete.webflux.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.webflux.model.Message;
import se.projektarbete.webflux.service.MessageService;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService service;

    @Autowired
    public MessageController(MessageService service) {
        this.service = service; // kopplar ihop controllern med service-klassen
    }

    @GetMapping
    public Flux<Message> getAllMessages() {
        return service.getAllMessages(); // hämtar alla meddelanden
    }

    @GetMapping("/{id}")
    public Mono<Message> getMessageById(@PathVariable Long id) {
        return service.getMessageById(id); // hämtar ett meddelande via id
    }

    @PostMapping
    public Mono<Message> createMessage(@RequestBody Message message) {
        return service.createMessage(message); // skapar ett nytt meddelande
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteMessage(@PathVariable Long id) {
        return service.deleteMessage(id); // tar bort ett meddelande via id
    }
}
