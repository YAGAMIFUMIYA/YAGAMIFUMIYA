package com.example.webapplicationtodo.repository;

import com.example.webapplicationtodo.entity.ToDo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

//    ToDo：リポジトリ
@Mapper
public interface ToDoMapper {
    //    すべての「すること」を取得します
    List<ToDo> selectAll();
    //    指定されたIDに対応する「すること」を取得します
    ToDo selectById(@Param("id") Integer id);
    //    することを登録します
    void insert(ToDo todo);
    //    指定された「すること」を更新します
    void update(ToDo todo);
    //    指定されたIDの「すること」を削除します
    void delete(@Param("id") Integer id);
}
