package org.example2.validation;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import org.example2.validation.with_annotation.ValidUser;

@Builder
@Data
//@ValidUser //собственная валидация через аннотацию
public class User {

    private Long id;

    @NotNull(message = "Age cannot be null")
    private Integer age;

    //    @NotNull(message = "Username cannot be null")
//    @Size(min = 2, max = 30, message = "Username must be between 2 and 30 characters")
    private String firstName;

    private String lastName;

    //    @Email(message = "Email should be valid")
    private String email;
    private String role;
}
