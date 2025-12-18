package com.sergiodev.academicenrollmentapi.exception;


public class ModelNotFoundException extends RuntimeException{

    public ModelNotFoundException(String message) {
        super(message);
    }

}
