package org.acme;

import org.eclipse.microprofile.reactive.messaging.Incoming;

import javax.enterprise.context.ApplicationScoped;
import java.nio.charset.StandardCharsets;

@ApplicationScoped
public class ConsumerService {

    @Incoming("my-incoming")
    public void consume(byte[] message) {
        String msg = new String(message, StandardCharsets.UTF_8);
        System.out.println("Mensagem recebida: " + msg);
    }
}