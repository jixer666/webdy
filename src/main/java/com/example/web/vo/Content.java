package com.example.web.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class Content implements Serializable {

    private String message;
    /*
    *
    * */
    private at_name_to_mid at_name_to_mid;


    private List<UserReply> members;


}
