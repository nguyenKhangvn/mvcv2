package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public ModelAndView index() {
        ModelAndView mv = new ModelAndView("home");
        mv.addObject("message", "Chào mừng bạn đến với Spring MVC không dùng Maven!");
        return mv;
    }
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Controller đã hoạt động!";
    }
}