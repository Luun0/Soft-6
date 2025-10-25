package org.example;

public class ChatApp {
    public static void main(String[] args) {
        Chat chat = new Chat(new TextMessage());
        chat.sendMessage("Hello");
        chat.setStrategy(new VoiceMessage());
        chat.sendMessage("Hi there");
    }
}