package com.cs.demo.rdttool;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RDTools {

    private final RestClient restClient;

    public RDTools(RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://localhost:8080")
                .build();
    }

    @Tool(description = "Get all RD users")
    public String getAllRdUsers() {

        return restClient.get()
                .uri("/rduser")
                .retrieve()
                .body(String.class);
    }

    @Tool(description = "Get RD total summary")
    public String getTotalSummary() {

        return restClient.get()
                .uri("/pttl")
                .retrieve()
                .body(String.class);
    }

    @Tool(description = "Get passbook by RD id")
    public String getPassbookByRid(int rid) {

        return restClient.get()
                .uri("/passbookById/{rid}", rid)
                .retrieve()
                .body(String.class);
    }

    @Tool(description = "Get user details by RD id")
    public String getUserDetails(int rid) {

        return restClient.get()
                .uri("/user/{rid}", rid)
                .retrieve()
                .body(String.class);
    }
}