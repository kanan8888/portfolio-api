package az.portfolioapi.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Slf4j
@Component
public class LoggingAspect {

    //----------//    CONTROLLER LOGGING    //-----------//
    @Around("execution(* az.portfolioapi.controller..*(..))")
    public Object logControllerMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();

        log.info("[CONTROLLER START] Method: {} | Params: {}",
                methodName, Arrays.toString(args));

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            int status = 0;

            if (result instanceof ResponseEntity<?> response) {
                status = response.getStatusCode().value();
            }

            String resultStr = (result == null)
                    ? "Result is null"
                    : (result.toString().length() < 500)
                    ? result.toString()
                    : "Result is too large to display";

            log.info("[CONTROLLER SUCCESS] Method: {} | Duration: {} ms | Status: {} | Response: {}",
                    methodName, duration, status, resultStr);
            return result;

        } catch (Throwable ex) {
            long duration = System.currentTimeMillis() - start;
            log.error("[CONTROLLER ERROR] Method: {} | Duration: {} ms | Exception: {} | Message: {}",
                    methodName,
                    duration,
                    ex.getClass().getSimpleName(),
                    ex.getMessage(),
                    ex);
            throw ex;
        }
    }


    //-----------//    SERVICE LOGGING     //-----------//
    @Around("execution(* az.portfolioapi.service..*(..))")
    public Object logServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args = joinPoint.getArgs();

        log.info("[SERVICE START] Method: {} | Params: {}",
                methodName, Arrays.toString(args));

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;

            String resultStr = (result == null)
                    ? "Result is null"
                    : (result.toString().length() < 500)
                    ? result.toString()
                    : "Result is too large to display";

            log.info("[SERVICE SUCCESS] Method: {} | Duration: {} ms | Result: {}",
                    methodName, duration, resultStr);
            return result;

        } catch (Throwable ex) {
            long duration = System.currentTimeMillis() - start;
            log.error("[SERVICE ERROR] Method: {} | Duration: {} ms | Exception Type: {}",
                    methodName, duration, ex.getClass().getSimpleName());
            throw ex;
        }
    }

}


//@Aspect
//@Slf4j
//@Component
//public class LoggingAspect {
//
//    // ---------- CONTROLLER LOGGING ----------
//
//    @Before("execution(* com.example.controller..*(..))")
//    public void logBeforeControllerMethod(JoinPoint joinPoint) {
//        log.info("Controller: Entering method - {}", joinPoint.getSignature().toShortString());
//    }
//
//    @AfterReturning(pointcut = "execution(* com.example.controller..*(..))", returning = "result")
//    public void logAfterReturningControllerMethod(JoinPoint joinPoint, Object result) {
//        log.info("Controller: Successfully exited method - {} with result: {}", joinPoint.getSignature().toShortString(), result);
//    }
//
//    @AfterThrowing(pointcut = "execution(* com.example.controller..*(..))", throwing = "ex")
//    public void logControllerException(JoinPoint joinPoint, Throwable ex) {
//        log.error("Controller: Exception in method - {} | Message: {}", joinPoint.getSignature().toShortString(), ex.getMessage());
//    }
//
//    // ---------- SERVICE LOGGING ----------
//
//    @Before("execution(* com.example.service..*(..))")
//    public void logBeforeServiceMethod(JoinPoint joinPoint) {
//        log.info("Service: Entering method - {}", joinPoint.getSignature().toShortString());
//    }
//
//    @AfterReturning(pointcut = "execution(* com.example.service..*(..))", returning = "result")
//    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
//        log.info("Service: Successfully exited method - {} with result: {}", joinPoint.getSignature().toShortString(), result);
//    }
//
//    @AfterThrowing(pointcut = "execution(* com.example.service..*(..))", throwing = "ex")
//    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
//        log.error("Service: Exception in method - {} | Message: {}", joinPoint.getSignature().toShortString(), ex.getMessage());
//    }
//}


