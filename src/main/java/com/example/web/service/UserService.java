package com.example.web.service;

import com.example.web.entity.User;
import com.example.web.entity.UserDTO;
import com.example.web.exception.CustomException;
import com.example.web.vo.UserRegisterVo;
import com.example.web.vo.UserVo;
import com.github.pagehelper.PageInfo;


/**
 * (User)表服务接口
 *
 * @author makejava
 */
public interface UserService {


    User login(UserDTO userDTO) throws CustomException;



    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    UserVo queryById(Integer id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<User> queryAll(Integer page, Integer size, Integer level);

    /**
     * 新增数据
     *
     * @param userRegisterVo 实例对象
     * @return 实例对象
     */
    User insert(UserRegisterVo userRegisterVo);

    /**
     * 修改数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    User update(User user);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    UserVo getSelf();

}
