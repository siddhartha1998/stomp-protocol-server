package com.example.stomp.server.controller;

import com.example.stomp.server.model.CheckTxnRequest;
import com.example.stomp.server.model.CheckTxnResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Slf4j
@Controller
public class StompServerController {

    private static final String VALID_USERNAME = "Your username";
    private static final String VALID_API_TOKEN = "Your Valid token";

    private final SimpMessagingTemplate messagingTemplate;

    public StompServerController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/nqrws/check-txn-status")
    public void handleCheckTxnStatus(@Payload CheckTxnRequest request) {
        log.info("Received transaction check request: {}", request);

        CheckTxnResponse response;

        if (VALID_USERNAME.equals(request.getUsername()) && VALID_API_TOKEN.equals(request.getApiToken())) {
            log.info("Credentials validated successfully for user: {}", request.getUsername());
            response = CheckTxnResponse.builder()
                    .status("SUCCESS")
                    .message("Transaction processed successfully")
                    .requestId(request.getRequestId())
                    .transactionId("TXN-" + System.currentTimeMillis())
                    .build();
        } else {
            log.warn("Invalid credentials provided for user: {}. apiToken: {}", request.getUsername(),
                    request.getApiToken());
            response = CheckTxnResponse.builder()
                    .status("FAILURE")
                    .message("Invalid Username or API Token")
                    .requestId(request.getRequestId())
                    .build();
        }

        // Sending response back to the user-specific destination
        log.info("Sending response: {}", response);
        messagingTemplate.convertAndSend("/user/nqrws/check-txn-status", response);
    }
}
