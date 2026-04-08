package com.example.web.vo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Result  {

    private int code;

    private boolean success;



    private String msg;

    private Object data;


    public static Result success(Object data){
        return new Result(200,true,"success",data);
    }

    public static Result fail(String msg){
        return new Result(500,false,msg,null);
    }
}
