# Используем легковесный образ Java для выполнения
FROM amazoncorretto:17.0.12

# Указываем рабочую директорию для приложения
WORKDIR /app

# Копируем готовый JAR-файл из вашего локального окружения в контейнер
COPY target/SpringBoot-1.0-SNAPSHOT.jar /app/app.jar

# Открываем порт 8080
EXPOSE 8080

# Запускаем приложение
CMD ["java", "-jar", "/app/app.jar"]
