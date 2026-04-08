package com.example.web.entity;

import java.time.LocalDateTime;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * (Sort)实体类
 *
 * @author makejava
 */
public class Sort implements Serializable {
    private static final long serialVersionUID = -54977530458546062L;
    /**
     * id
     */
    private Integer id;
    /**
     * 分类名字
     */
    private String name;
    /**
     * 分类的描述
     */
    private String introduction;
    /**
     * 图片地址
     */
    private String picurl;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}

