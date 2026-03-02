package com.kusakra.game.isebouken.model;

/**
 * @author KUSA
 */
public class Response {
    String status;
    String message;
    public Response(String status, String message) {
        this.status = status;
        this.message = message;
    }
}
