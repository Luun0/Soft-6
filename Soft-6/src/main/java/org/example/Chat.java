package org.example;

public class Chat {
    private MessageStrategy strategy;

    public Chat(MessageStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(MessageStrategy strategy) {
        this.strategy = strategy;
    }

    public void sendMessage(String text) {
        strategy.send(text);
    }
}