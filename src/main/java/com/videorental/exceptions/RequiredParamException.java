package com.videorental.exceptions;

public class RequiredParamException extends Exception {
    public RequiredParamException(String message){
        super(message);
    }
}