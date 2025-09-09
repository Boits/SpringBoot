package org.example2.validation.with_annotation;

import org.example2.validation.User;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

@Component
public class MyUserValidator implements ConstraintValidator<ValidUser, User> {

    @Override
    public boolean isValid(User user, ConstraintValidatorContext context) {
        // Проверка всех полей
        boolean valid = true;

        if (user.getAge() == null || user.getAge() < 18) {
            context.buildConstraintViolationWithTemplate("Age must be at least 18")
                    .addPropertyNode("age")
                    .addConstraintViolation();
            valid = false;
        }

        if (user.getFirstName() == null || user.getFirstName().length() < 2 || user.getFirstName().length() > 30) {
            context.buildConstraintViolationWithTemplate("Username must be between 2 and 30 characters")
                    .addPropertyNode("firstName")
                    .addConstraintViolation();
            valid = false;
        }

        if (user.getEmail() == null || !user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            context.buildConstraintViolationWithTemplate("Email should be valid")
                    .addPropertyNode("email")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}
