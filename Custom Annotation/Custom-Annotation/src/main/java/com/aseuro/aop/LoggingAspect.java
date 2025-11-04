package com.aseuro.aop;

import com.aseuro.annotation.LogExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("@annotation(logExecutionTime)")
    public Object logExecutionDetails(ProceedingJoinPoint joinPoint, LogExecutionTime logExecutionTime) throws Throwable {
        long startTime = System.currentTimeMillis();

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getDeclaringTypeName() + "." + signature.getName();
        Object[] args = joinPoint.getArgs();

        logger.info("Executing Method: {}", methodName);
        logger.info("Parameters: {}", Arrays.toString(args));

        Object result = null;

        try {
            result = joinPoint.proceed();  // Execute the actual method
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            logger.info("Method {} executed successfully in {} ms", methodName, duration);
            logger.info("Return Value: {}", result);

            return result;

        } catch (Exception ex) {
            long endTime = System.currentTimeMillis();
            logger.error("Exception in method: {} | Time taken: {} ms | Error: {}",
                         methodName, (endTime - startTime), ex.getMessage(), ex);
            throw ex; // rethrow so global exception handler can catch it
        }
    }
}
