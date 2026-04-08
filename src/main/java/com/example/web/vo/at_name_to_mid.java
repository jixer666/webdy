package com.example.web.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public
class at_name_to_mid implements Serializable {
    private String username;
    private int id;
}
