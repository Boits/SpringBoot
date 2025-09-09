package org.example2.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

//@Configuration
//@EnableAspectJAutoProxy //Нужна в чистом Spring (без Boot)
//В Spring Boot (3.x, 6.x) добавлять @EnableAspectJAutoProxy не обязательно – AOP включается автоматически
//public class AopConfig {
//}
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    //OrderService — это target object

    //Advice - @Before - когда внедряем
    //Pointcut - execution - фильтруем для каких конктретно join points
    @Before("execution(* org.example2.service.OrderService.*(..))")
    public void beforeMethod(JoinPoint joinPoint) {
        //Используется для логирования, проверки условий и т.д.
        Object target = joinPoint.getTarget();
        System.out.println("Target object: " + target.getClass()); //class org.example2.service.OrderService
        log.info("Before method {}() execution. Args: {}", joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    @AfterReturning(pointcut = "execution(* org.example2.service.OrderService.*(..))",
            returning = "result")
    public void afterReturningMethod(JoinPoint joinPoint, Object result) {
        //Выполняется после успешного завершения метода.
        //Используется для логирования результатов или выполнения действий на основе результата метода.
        log.info("Method {}() returned: {}", joinPoint.getSignature().getName(), result);
    }

    @After("execution(* org.example2.service.OrderService.*(..))")
    public void afterMethod(JoinPoint joinPoint) {
        //Используется для очистки ресурсов или завершения логирования.
        log.info("After method {}() execution. Args: {}", joinPoint.getSignature().getName(), joinPoint.getArgs());
    }

    @Around("execution(* org.example2.service.OrderService.*(..))")
    public Object aroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        //Оборачивает выполнение метода, позволяя контролировать как до, так и после его выполнения.
        //Используется для более сложной логики,
        //такой как изменение поведения метода или управление его выполнением.

        log.info("Around method {}() before execution target method", joinPoint.getSignature().getName());

        Object result = joinPoint.proceed(); // Выполнение целевого метода

        log.info("Around method {}() after execution target method; Result: {}", joinPoint.getSignature().getName(), result);

        return result;
    }

    @AfterThrowing(pointcut = "execution(* org.example2.service.OrderService.*(..))",
            throwing = "exception")
    public void afterThrowingMethod(JoinPoint joinPoint, Throwable exception) {
        //не предотвращает выбрасывание исключений, она только реагирует после их возникновения.
        log.error("Method {}() threw exception {}. Args: {}", joinPoint.getSignature().getName(),
                exception.getMessage(),
                joinPoint.getArgs());
        throw new RuntimeException("Другое исключение в методе afterThrowingMethod()");
    }

    /**
2025-03-16T15:10:15.259+01:00  INFO 9924 --- [nio-8080-exec-3] org.example2.service.aop.LoggingAspect   : Around method createOrder() before execution target method
Target object: class org.example2.service.OrderService
2025-03-16T15:10:18.349+01:00  INFO 9924 --- [nio-8080-exec-3] org.example2.service.aop.LoggingAspect   : Before method createOrder() execution. Args: [details]
Order created with details: details
2025-03-16T15:10:18.350+01:00  INFO 9924 --- [nio-8080-exec-3] org.example2.service.aop.LoggingAspect   : Method createOrder() returned: null
2025-03-16T15:10:18.350+01:00  INFO 9924 --- [nio-8080-exec-3] org.example2.service.aop.LoggingAspect   : After method createOrder() execution. Args: [details]
2025-03-16T15:10:18.350+01:00  INFO 9924 --- [nio-8080-exec-3] org.example2.service.aop.LoggingAspect   : Around method createOrder() after execution target method; Result: null

     Если ошибка:
2025-03-16T15:07:15.245+01:00  INFO 13980 --- [nio-8080-exec-1] org.example2.service.aop.LoggingAspect: Around method createOrder() before execution target method
Target object: class org.example2.service.OrderService
2025-03-16T15:07:15.248+01:00  INFO 13980 --- [nio-8080-exec-1] org.example2.service.aop.LoggingAspect   : Before method createOrder() execution. Args: [details]
Order created with details: details
2025-03-16T15:07:24.163+01:00 ERROR 13980 --- [nio-8080-exec-1] org.example2.service.aop.LoggingAspect   : Method createOrder() threw exception My custom exception. Args: [details]
2025-03-16T15:07:24.163+01:00  INFO 13980 --- [nio-8080-exec-1] org.example2.service.aop.LoggingAspect   : After method createOrder() execution. Args: [details]
2025-03-16T15:35:07.777+01:00 ERROR 2980 --- [nio-8080-exec-1] o.e.exception.GlobalExceptionHandler     : Unexpected error occurred: Другое исключение в методе afterThrowingMethod()

     При исключении выполняется метод: @AfterThrowing, а метод @AfterReturning не вызывается.
     При обычном выполнении наоборот выполняется @AfterReturning и не выполняется @AfterThrowing.
     Все остальные методы работают в обычном режиме.

     */
}
