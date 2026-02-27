package com.Bulalo.malone.example;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import com.Bulalo.malone.dto.Message;

public class SimulateWs implements CommandLineRunner {

    private final SimpMessagingTemplate messagingTemplate;

    public SimulateWs(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("WebSocket Simulator*******************************");
        System.out.println("Enter the message and press enter to sent....");

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();
            if (input.isBlank()) {
                continue;
            }

            Message msg = new Message(input, "SERVER");
            //broadcast Channel1
            messagingTemplate.convertAndSend("/topic/channel1", msg);
            System.out.println("*****************Message sent: " + input);
        }
    }

}
