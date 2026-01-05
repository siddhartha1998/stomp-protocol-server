package com.example.stomp.server.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckTxnResponse {
    private String status;
    private String message;
    private String requestId;
    private String transactionId;
}
