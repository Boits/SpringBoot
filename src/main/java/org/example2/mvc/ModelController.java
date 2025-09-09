package org.example2.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/api")
public class ModelController {

    //В этом примере атрибут name добавляется в модель и будет доступен в представлении.
    @GetMapping("/greeting")
    public String greeting(Model model) {
        model.addAttribute("name", "John");
        return "greeting";  // возвращаем представление "greeting.html"
    }

    @GetMapping("/home")
    public String home(ModelMap modelMap) {
        modelMap.addAttribute("title", "Home Page");
        modelMap.addAttribute("user", "John Doe");
        return "home";  // возвращаем представление "home.html"
    }

    @GetMapping("/example")
    public ModelAndView example() {
        ModelAndView mav = new ModelAndView("exampleView"); // Имя представления
        mav.addObject("message", "Hello, World!"); // Данные модели
        return mav;
    }

    @ModelAttribute
    public void addAttributes(Model model) {
        model.addAttribute("appName", "My Application");
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";  // "appName" будет доступен в представлении
    }

    @GetMapping("/user/{id}")
    @ResponseBody
    public Long getUser(@PathVariable("id") Long userId) {
        // Логика обработки
        return userId;
    }

    @GetMapping("/search")
    @ResponseBody
    public String search(@RequestParam("query") String query) {
        // Логика обработки
        return query;
    }

}
