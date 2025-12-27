package com.bahad.chatbotservice.web;

import com.bahad.chatbotservice.agents.AIAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {
   private AIAgent aiAgent;

   public ChatController(AIAgent aiAgent) {
       this.aiAgent = aiAgent;
   }
    @GetMapping(value = "/chat")
   public String chat(String query) {
       return aiAgent.askAgent(query) ;
   }


}
