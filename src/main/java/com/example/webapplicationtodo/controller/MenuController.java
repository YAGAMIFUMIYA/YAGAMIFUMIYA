package com.example.webapplicationtodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

//Menuコントローラー
@Controller
@RequestMapping("/")
public class MenuController {
    @GetMapping
    public String showMenu(){
//        templatesフォルダ配下のmenu.htmlを表示
        return "menu";
    }
}
