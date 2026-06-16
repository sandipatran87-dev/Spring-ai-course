package com.cs.demo.memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Memoryctrl {
	
	 private final ChatClient chatClient;

	    public Memoryctrl(ChatClient.Builder builder,
	                      ChatMemory chatMemory) {

	        this.chatClient = builder.defaultAdvisors( MessageChatMemoryAdvisor.builder(chatMemory).build() )
	                .build();
	    }

	    @GetMapping("/chat")
	    public String chat(@RequestParam String conversationId,
	                       @RequestParam String message) {

	        return chatClient.prompt()
	                .user(message)
	                .advisors(a -> a.param(
	                        ChatMemory.CONVERSATION_ID,
	                        conversationId))
	                .call()
	                .content();
	    }
	    
}
