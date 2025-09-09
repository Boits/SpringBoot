package org.example2.security.basic;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Collection;

@RestController
public class SecurityController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/user")
    public String user(Principal principal, HttpSession session) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Получение имени пользователя
        String userName2 = principal.getName(); //или Получение имени пользователя
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        return userName2;
    }

    @GetMapping("/session")
    public String sessionInfo(HttpSession session) {
        // Установить атрибут сессии
        session.setAttribute("myAttribute", "myAttributeValue");

        // Получить идентификатор сессии
        String sessionId = session.getId();

        // Получить время создания сессии
        long creationTime = session.getCreationTime();

        // Получить атрибут сессии
        String attributeValue = (String) session.getAttribute("myAttribute");

        return "Session ID: " + sessionId + ", Created at: " + creationTime + ", Attribute value: " + attributeValue;
    }

}
