//package org.example2.security.oauth2.client;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
//import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
//import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//
///**
// * Контроллер для OAuth2 Client
// */
//@RestController
//@RequiredArgsConstructor
//public class SecurityOAuth2ClientController {
//
//    private final OAuth2AuthorizedClientService authorizedClientService;
//
//    @GetMapping("/user-info")
//    public String user(@RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient authorizedClient,
//                       @AuthenticationPrincipal OAuth2User principal) {
//        // Получаем токен
//        String accessToken = authorizedClient.getAccessToken().getTokenValue();
//
//        // Получаем информацию о пользователе
//        String name = principal.getAttribute("preferred_username");
//        String email = principal.getAttribute("email");
//
//        return "Hello, " + name + " (" + email + ") - Token: " + accessToken;
//    }
//}
