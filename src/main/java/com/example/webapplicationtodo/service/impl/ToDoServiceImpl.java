package com.example.webapplicationtodo.service.impl;

import com.example.webapplicationtodo.service.ToDoService;
import com.example.webapplicationtodo.repository.ToDoMapper;
import com.example.webapplicationtodo.entity.ToDo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class  ToDoServiceImpl implements ToDoService {
    private final ToDoMapper toDoMapper;

    @Override
    public List<ToDo> findAllToDo(){
        return toDoMapper.selectAll();
    }
    @Override
    public  ToDo findByIdToDo(Integer id) {
        return toDoMapper.selectById(id);
    }
    @Override
    public void insertToDo(ToDo todo) {
        toDoMapper.insert(todo);
    }
    @Override
    public void updateToDo(ToDo todo) {
        toDoMapper.update(todo);
    }
    @Override
    public void deleteToDo(Integer id) {
        toDoMapper.delete(id);
    }
}
