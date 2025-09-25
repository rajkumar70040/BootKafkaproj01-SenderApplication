package com.nit.sender;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PublisherApp implements CommandLineRunner {

    @Autowired
    private KafkaTemplate<String, String> template;

    @Value("${topic.name}")
    private String topicName;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("PublisherApp started...");
        Scanner sc = new Scanner(System.in);
        String msg;

        do {
            System.out.print("Enter message: ");
            msg = sc.nextLine();
            template.send(topicName, msg);
        } while (!msg.equalsIgnoreCase("end"));

        sc.close();
        System.out.println("PublisherApp stopped.");
    }
}
