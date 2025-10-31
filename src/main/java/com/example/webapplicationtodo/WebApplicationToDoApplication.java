package com.example.webapplicationtodo;

import com.example.webapplicationtodo.entity.ToDo;
import com.example.webapplicationtodo.repository.ToDoMapper;

import com.example.webapplicationtodo.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@RequiredArgsConstructor
@SpringBootApplication
public class WebApplicationToDoApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebApplicationToDoApplication.class, args);
//                .getBean(WebApplicationToDoApplication.class).exe();
    }
//    //    DI
//    private final ToDoService service;
//    public void exe() {
////        全件検索
//        System.out.println("----全件検索----");
//        for (ToDo row : service.findAllToDo()) {
//            System.out.println(row);
//        }
////        1件検索
//        System.out.println("----1件検索----");
//        ToDo todo = service.findByIdToDo(1);
////        登録
////        登録データ作成
//        ToDo toDo = new ToDo();
//        todo.setTodo("サービスのテスト");
//        todo.setDetail("ToDo登録サービス");
//        service.insertToDo(todo);
//        System.out.println("----登録確認----");
//        System.out.println(service.findByIdToDo(4));
////        更新
//        ToDo target = service.findByIdToDo(4);
//        target.setTodo("サービスのテスト：更新");
//        target.setDetail("ToDo更新サービス");
//        service.updateToDo(target);
//        System.out.println("----更新確認----");
//        System.out.println(service.findByIdToDo(4));
////        削除
//        service.deleteToDo(4);
//        System.out.println("----削除確認----");
//        for (ToDo row : service.findAllToDo()) {
//            System.out.println(row);
//        }
//    }
}
