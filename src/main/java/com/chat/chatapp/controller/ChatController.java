package com.chat.chatapp.controller;

import com.chat.chatapp.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// it handle all incoming messages
@Controller
public class ChatController {

    @MessageMapping("/sendMessage")   // map websocket messages to destination
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message){
        return message;
    }
    @GetMapping("chat")
    public String chat(){
        return "chat";
    }
}
