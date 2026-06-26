package org.example.part4;

public class BaseException extends RuntimeException {
    public String message;
    public Long errorCode;

    public BaseException(String message){
        super(message);
    }


}
