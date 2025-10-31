package com.example.chat_Application.Contoller;

import com.example.chat_Application.chatMessage.chatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class message_controller {
    @MessageMapping("/sendmessage")
    @SendTo("/topic/message")
    public chatMessage sender(chatMessage message){
        return message;
    }
    @GetMapping("/chat")
    public String chat(){
        return "chat";
    }

}
