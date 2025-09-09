package org.example2.validation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;
import org.springframework.validation.Errors;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class UserValidator implements Validator {

    private final LocalValidatorFactoryBean validator;

    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        // Сначала проверяем аннотации
        validator.validate(target, errors);

        // Ваши кастомные проверки

        User user = (User) target;

//        if (Objects.isNull(user.getAge()) ||
//                user.getAge() < 18) {
//            errors.rejectValue("age", "age.invalid", "Age must be at least 18");
//        }

        if (Objects.isNull(user.getFirstName()) ||
                user.getFirstName().length() < 2 ||
                user.getFirstName().length() > 30) {
            errors.rejectValue("firstName", "firstName.invalid", "Username must be between 2 and 30 characters");
        }
        if (Objects.isNull(user.getEmail()) ||
                !user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            errors.rejectValue("email", "email.invalid", "Email should be valid");
        }
    }
}