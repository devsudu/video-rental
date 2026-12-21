package com.videorental.exceptions;

public class VideoNotFoundException extends Exception {
    public VideoNotFoundException(String message){
        super(message);
    }
}