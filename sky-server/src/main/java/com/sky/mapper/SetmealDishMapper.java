package com.sky.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SetmealDishMapper {

    List<Long> getDishIdBySetmealId(List<Long> id);

    @Delete("delete from dish where id = #{id}")
    void deleteById(Long id);
}
