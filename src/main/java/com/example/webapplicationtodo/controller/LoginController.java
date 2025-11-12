package com.example.webapplicationtodo.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
//@RequestMapping("/")
public class LoginController {
    @GetMapping("/")public String menu(Model model, OAuth2AuthenticationToken authentication){
        if(authentication != null){
            var name = authentication.getPrincipal().getAttributes().get("name");
            model.addAttribute("user", name);
        }
        return "todo/list";
    }

}
