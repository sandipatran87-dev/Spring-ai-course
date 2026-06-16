package com.cs.demo.chatcntrl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cs.demo.rdttool.RDTools;

import reactor.core.publisher.Flux;

@RestController
public class ChatController {
	
	private final ChatClient chatClient;
	
	
	 public ChatController(ChatClient.Builder builder) {
	       this.chatClient = builder.build();
	    }
	 
	 
	    
	 
	  @GetMapping("/chat/{msg}")
	    public String chat(@PathVariable String msg) {

	        return chatClient.prompt()
	                .user(msg)
	                .call()
	                .content();
	    }
	  
	  @GetMapping("/stream")
	  public Flux<String> stream() {

	      return chatClient.prompt()
	              .user("I'm visiting Hilton Head soon. Can you give me 10 places I must visit?")
	              .stream()
	              .content();
	  }
	  
	  @GetMapping("/joke")
	  public ChatResponse joke() {

	      return chatClient.prompt()
	              .user("Tell me a dad joke about dogs")
	              .call()
	              .chatResponse();
	  }

	  
	 
}
