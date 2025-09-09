TODO:
1) Запустить Keycloak в Docker:

docker run --name keycloak \
-p 8083:8080 \
-e KEYCLOAK_ADMIN=admin \
-e KEYCLOAK_ADMIN_PASSWORD=admin \
quay.io/keycloak/keycloak:24.0.2 \
start-dev

2) Можно посмотреть настройки Keycloak тут:
http://localhost:8083/admin/master/console/

=========================================
Настройка Keycloak в UI http://localhost:8083

Create Realm
Realm name: demo-realm

=========================================
Create Client
Client ID: spring-app-client
Root URL: http://localhost:8080/login/oauth2/code/keycloak

Create User
Username: user1
Email: user1@example.com
Password: user1
ID: 144c9585-74b4-4943-86d0-2586981a0508

registrationId = keycloak

=========================================
Client ID: spring-app-client-2
Client Protocol: openid-connect
Root URL: http://localhost:8080

Client Authentication: Authorization
Authorization: Authorization (для поддержки Authorization Code Flow)
Authentication Flow: Standard Flow
Valid Redirect URIs: http://localhost:8080/login/oauth2/code/keycloak

=========================================
user2
ID: 88136ed3-77e1-46d8-ba97-c45cc048a490
Username: user2
Email: user2@example.com
Password: user2
=========================================


