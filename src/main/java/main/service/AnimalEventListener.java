package main.service;

import main.config.RabbitMQConfig;
import main.service.NotificationHub;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AnimalEventListener {

    private final NotificationHub hub;

    public AnimalEventListener(NotificationHub hub) {
        this.hub = hub;
    }

    @RabbitListener(queues = "#{userInstanceQueue.name}")
    public void onAnimalEvent(Map<String, Object> event) {
        String type = (String) event.get("type");
        Object id = event.get("animalId");
        Object name = event.get("animalName");

        String msg = "ANIMAL_DELETED".equals(type)
                ? "Animal deleted (id=" + id + ")"
                : type + ": " + name + " (id=" + id + ")";

        System.out.println("RabbitMQ event received: " + msg);
        hub.broadcast(msg);
    }
}
