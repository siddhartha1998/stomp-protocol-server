# STOMP Server

This project is a Spring Boot implementation of a STOMP server designed to mock the STOMP WebSocket server. It handles transaction status check requests from STOMP clients and provides appropriate responses based on credential validation.

## Architecture & Components

### 1. [WebSocketConfig](file:///c:/Users/LEGION/.gemini/antigravity/stomp/stomp%20server/src/main/java/com/example/stomp/server/config/WebSocketConfig.java)
- Configures the STOMP message broker.
- **Broker Destinaton Prefixes**: `/topic`, `/queue`, `/user`.
- **Application Destination Prefix**: `/app`.
- **STOMP Endpoint**: `/nqrws` (Supports SockJS and CORS).

### 2. [StompServerController](file:///c:/Users/LEGION/.gemini/antigravity/stomp/stomp%20server/src/main/java/com/example/stomp/server/controller/StompServerController.java)
- Handles incoming STOMP messages mapped to `/app/check-txn-status`.
- Performs credential validation and returns responses to user-specific queues.

### 3. Models
- [CheckTxnRequest](file:///c:/Users/LEGION/.gemini/antigravity/stomp/stomp%20server/src/main/java/com/example/stomp/server/model/CheckTxnRequest.java): Represents the incoming transaction check request.
- [CheckTxnResponse](file:///c:/Users/LEGION/.gemini/antigravity/stomp/stomp%20server/src/main/java/com/example/stomp/server/model/CheckTxnResponse.java): Represents the response sent back to the client.

## Credential Validation

The server implements a basic security check for incoming requests. A request must contain the following credentials to receive a `SUCCESS` response:

| Field | Required Value   |
| :--- |:-----------------|
| `username` | `your username`  |
| `api_token` | `your-api token` |

If the credentials do not match, the server returns a `FAILURE` status with a message: `"Invalid Username or API Token"`.

## Endpoints

- **Connection URL**: `ws://localhost:8080/nqrws`
- **Destination (Send)**: `/app/check-txn-status`
- **Subscription (Receive)**: `/user/nqrws/check-txn-status`

## Setup & Execution

1.  **Build**:
    ```bash
    mvn clean compile
    ```
2.  **Run**:
    ```bash
    mvn spring-boot:run
    ```

## Example Client Interaction

When a client sends a payload:
```json
{
  "username": "admin",
  "api_token": "nepalpay-token-123",
  "request_id": "req-001",
  "merchant_id": "m-001"
}
```

The server responds on the user-specific queue with:
```json
{
  "status": "SUCCESS",
  "message": "Transaction processed successfully",
  "requestId": "req-001",
  "transactionId": "TXN-1736051234567"
}
```
