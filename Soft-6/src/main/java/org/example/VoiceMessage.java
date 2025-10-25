package org.example;

public class VoiceMessage implements MessageStrategy {
    public void send(String text) {
        System.out.println("Voice: " + text);
    }
}