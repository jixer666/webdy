package com.example.web.exception;

import lombok.Data;

/**
 * @author
 * description:
 **/
@Data
public class LdException extends RuntimeException {

    private Integer code;

    private String description;


    public LdException(Integer code, String description) {
        super(description);
        this.code = code;
        this.description = description;
    }

    public LdException(LdExceptionEnum exceptionEnum) {

        super(exceptionEnum.EXPIRE_ERROR.getDescription());
        this.code = exceptionEnum.EXPIRE_ERROR.getCode();
        this.description = exceptionEnum.EXPIRE_ERROR.getDescription();
    }

}
