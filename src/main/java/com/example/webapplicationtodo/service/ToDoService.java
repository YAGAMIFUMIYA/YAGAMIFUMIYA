package com.example.webapplicationtodo.service;
//ToDo：サービス
import java.util.List;
import com.example.webapplicationtodo.entity.ToDo;
public interface ToDoService {
//    することをすべて検索します
    List<ToDo> findAllToDo();
//    指定されたIDの「すること」を検索します。
    ToDo findByIdToDo(Integer id);
//    することを新規に登録します
    void insertToDo(ToDo todo);
//    することを更新します
    void updateToDo(ToDo todo);
//    指定されたIDの「すること」を削除します
    void deleteToDo(Integer id);

}
