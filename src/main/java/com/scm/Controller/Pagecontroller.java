package com.scm.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class Pagecontroller {

    @RequestMapping("/home")
    public String home(Model model){
        System.out.println("Home Page Handler");

        // Sending data to view
        model.addAttribute("greeting", "Welcome to Spring MVC!");
        model.addAttribute("YotubeChannel", "Codewith durgesh");
        return "home";
    }

}
