package com.choicemate.model.response;

public class ApiResponse<T> {

    private boolean success;
    private T data;
    private String message;
    private String errorCode;

    public static <T> ApiResponse<T> success(T data, String message) {
        ApiResponse<T> r = new ApiResponse<T>();
        r.success = true;
        r.data = data;
        r.message = message;
        return r;
    }

    public static <T> ApiResponse<T> fail(String message, String errorCode) {
        ApiResponse<T> r = new ApiResponse<T>();
        r.success = false;
        r.message = message;
        r.errorCode = errorCode;
        return r;
    }

    public boolean isSuccess()         { return success; }
    public void setSuccess(boolean v)  { this.success = v; }
    public T getData()                 { return data; }
    public void setData(T v)           { this.data = v; }
    public String getMessage()         { return message; }
    public void setMessage(String v)   { this.message = v; }
    public String getErrorCode()       { return errorCode; }
    public void setErrorCode(String v) { this.errorCode = v; }
}
