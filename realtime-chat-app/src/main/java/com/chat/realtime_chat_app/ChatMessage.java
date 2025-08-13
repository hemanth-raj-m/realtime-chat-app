package com.chat.realtimechatapp;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder // Using the builder pattern is a nice way to construct objects
public class ChatMessage {
    private String content;
    private String sender;
    private MessageType type;

    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE
    }
}