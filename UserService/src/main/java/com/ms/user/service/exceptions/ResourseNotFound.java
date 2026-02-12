package com.ms.user.service.exceptions;

public class ResourseNotFound extends RuntimeException{

    public ResourseNotFound(){
        super("Resourse Not Found on server!!");
    }

    public ResourseNotFound(String msg){
        super(msg);
    }

}
