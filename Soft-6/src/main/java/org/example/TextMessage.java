package org.example;

public class TextMessage implements MessageStrategy {
    public void send(String text) {
        System.out.println("Text: " + text);
    }
}