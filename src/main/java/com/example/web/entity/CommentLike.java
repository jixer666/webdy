package com.example.web.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * (CommentLike)实体类
 *
 * @author makejava
 */
public class CommentLike implements Serializable {
    private static final long serialVersionUID = -11485713076290089L;

    private Integer id;

    private Integer commentId;

    private Integer userId;


}

