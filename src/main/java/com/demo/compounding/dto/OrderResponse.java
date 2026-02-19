package com.demo.compounding.dto;

import lombok.Data;

@Data
public class OrderResponse<T> {

    private boolean success;
    private String message;
    private T data;
    private int code;

    public OrderResponse() {
    }

    public OrderResponse(boolean success, String message, T data, int code) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.code = code;
    }

    public static <T> OrderResponse<T> ok(T data) {
        OrderResponse<T> response = new OrderResponse<>();
        response.setSuccess(true);
        response.setMessage("Operation successful");
        response.setData(data);
        response.setCode(200);
        return response;
    }

    public static <T> OrderResponse<T> ok(T data, String message) {
        OrderResponse<T> response = new OrderResponse<>();
        response.setSuccess(true);
        response.setMessage(message);
        response.setData(data);
        response.setCode(200);
        return response;
    }

    public static <T> OrderResponse<T> fail(String message) {
        OrderResponse<T> response = new OrderResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        response.setData(null);
        response.setCode(200);
        return response;
    }
}
