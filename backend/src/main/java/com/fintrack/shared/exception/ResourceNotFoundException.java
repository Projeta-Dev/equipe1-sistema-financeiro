package com.fintrack.shared.exception;


public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, Long id){
        super(resource + " " + id + " Não encontrado");
    }
}
