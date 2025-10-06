package com.chat.chatapp.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChatMessage {
    public void setContent(String content) {
        this.content = content;
    }

    private Long id;
    private String sender;

    public String getSender() {
        return sender;
    }

    public Long getId() {
        return id;
    }

    private String content;

    public String getContent() {
        return content;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }
}
