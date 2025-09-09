package org.example2.security.oauth2.resource_server;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * Контроллеры для OAuth2 Resource Server
 */
@RestController
public class SecurityOAuth2ResourceServerController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/hello")
    public String hello(@AuthenticationPrincipal Jwt jwt, Authentication authentication) {
        //можно сделать в фильтре проверку ролей и сохранение в БД например
        List<String> roles = ((Map<String, List<String>>) jwt.getClaims().get("realm_access")).get("roles");
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        return "Hello, " + jwt.getClaimAsString("preferred_username") +
                " (" + jwt.getClaimAsString("email") + ")";
    }

    @PreAuthorize("hasRole('USER_QWE')") //403
    @GetMapping("/hello2")
    public String hello2(@AuthenticationPrincipal Jwt jwt) {
        return "Hello2, " + jwt.getClaimAsString("preferred_username") +
                " (" + jwt.getClaimAsString("email") + ")";
    }
}
