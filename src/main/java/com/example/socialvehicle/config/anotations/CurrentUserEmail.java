package com.example.socialvehicle.config.anotations;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.lang.annotation.*;

@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@AuthenticationPrincipal
public @interface CurrentUserEmail {
    // Anotação criada para buscar o email do usuário logado
}
