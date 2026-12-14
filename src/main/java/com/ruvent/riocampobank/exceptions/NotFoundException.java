package com.ruvent.riocampobank.exceptions;

public class NotFoundException extends RuntimeException{

    public NotFoundException(String error){
        super(error);
    }


}
