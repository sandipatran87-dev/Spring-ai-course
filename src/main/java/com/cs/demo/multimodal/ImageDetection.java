package com.cs.demo.multimodal;


import org.springframework.core.io.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ImageDetection {
	
	private final ChatClient chatClient;

	@Value("classpath:/static/images/Imag.png")
	private Resource sampleImage;

    public ImageDetection(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/image-to-text")
    public String imageToText() {

        return chatClient.prompt()
                .user(u -> {
                    u.text("Can you please describe what you see in the following image?");
                    u.media(MimeTypeUtils.IMAGE_PNG, sampleImage);
                })
                .call()
                .content();
	    }
    
    @GetMapping("/test")
    public String test() {
        return chatClient.prompt()
                .user("Hello")
                .call()
                .content();
    }
}