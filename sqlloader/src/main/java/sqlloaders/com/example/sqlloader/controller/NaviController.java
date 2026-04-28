package sqlloaders.com.example.sqlloader.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NaviController {

    @GetMapping("/home")
    public String home(){
        return "hello";
    }

}
