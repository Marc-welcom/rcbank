package com.ruvent.riocampobank.exceptions;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String error){
        super(error);
    }

}
