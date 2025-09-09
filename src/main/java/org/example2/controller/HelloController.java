package org.example2.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example2.exception.ResourceNotFoundException;
import org.example2.service.AppProperties;
import org.example2.service.OrderService;
import org.example2.validation.User;
import org.example2.validation.UserValidator;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


//@NoArgsConstructor - генерирует конструктор без параметров (пустой конструктор)
//может быть полезен для классов,
// где поля будут инициализироваться позже или когда это требуется для фреймворков, таких как Hibernate.

//@AllArgsConstructor - создает конструктор с параметрами для всех полей,
// включая поля с модификатором доступа private. (могут быть null или неинициализированы)
@RequiredArgsConstructor //создает конструктор только для полей, помеченных как final,
// или для полей, помеченных аннотацией @NonNull.
@RestController
//@Validated // Активация валидации для всего класса
public class HelloController {

    private final AppProperties properties;
    private final OrderService orderService;
    private final UserValidator userValidator;

    /**
     * Аннотация @InitBinder в Spring используется для настройки WebDataBinder,
     * который отвечает за связывание данных из HTTP-запросов
     * с объектами моделей (например, вашими классами, такими как User).
     *
     * @param binder
     */
    @InitBinder("user")
    protected void initBinder(WebDataBinder binder) {
        binder.setValidator(userValidator);
    }

    @GetMapping("/properties")
    public ResponseEntity<AppProperties> getProperties() {
        orderService.createOrder("details");
//        if (true) throw new ResourceNotFoundException("my Exception");
        return ResponseEntity.ok(properties);
    }

    @PostMapping("/validate")
    public ResponseEntity<User> validate(@Valid @RequestBody User user) {
        System.out.println("Validate user");

        return ResponseEntity.ok(user);
    }
}
