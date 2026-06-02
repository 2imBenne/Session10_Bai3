package com.session10_bai3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* com.session10_bai3.service.InventoryService.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            logger.info("Ham {} chay mat {} ms", methodName, executionTime);

            if (executionTime > 500) {
                logger.warn("[Performance Alert] Ham {} qua cham ({} ms)", methodName, executionTime);
            }

            return result;
        } catch (IllegalArgumentException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.warn("Loi nghiep vu tai ham {}: {} (thoi gian: {} ms)", methodName, e.getMessage(), executionTime);
            throw e;
        } catch (DataAccessException e) {
            long executionTime = System.currentTimeMillis() - startTime;
            logger.error("Loi he thong tai ham {}: {} (thoi gian: {} ms)", methodName, e.getMessage(), executionTime);
            throw e;
        }
    }
}
