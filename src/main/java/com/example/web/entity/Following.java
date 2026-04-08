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
 * 用户关注分组表(Following)实体类
 *
 * @author makejava
 */

public class Following implements Serializable {
    private static final long serialVersionUID = 287611941929437209L;
    /**
     * 主键id
     */
    private Long id;
    /**
     * 用户id
     */
    private Integer userId;
    /**
     * 追随人的id
     */
    private Integer follwingId;
    /**
     * 创建时间
     */

    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}

