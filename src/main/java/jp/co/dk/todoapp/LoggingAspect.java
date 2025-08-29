package jp.co.dk.todoapp;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

	@Around("execution(* jp.co.dk.todoapp.web..*Controller.*(..))")
	public Object loggingController(ProceedingJoinPoint joinPoint) throws Throwable {
		String clasName = getAopTargetClassName(joinPoint);
		String methodName = getAopTargetMethodName(joinPoint);

		Object[] args = joinPoint.getArgs();

		log.info("■{}#{} args:{}", clasName, methodName, args);

		Object result = joinPoint.proceed();

		log.info("■{}#{} result:{}", clasName, methodName, result);

		return result;

	}

	@Around("execution(* jp.co.dk.todoapp.domain.service..*Service.*(..))")
	public Object loggingService(ProceedingJoinPoint joinPoint) throws Throwable {
		String clasName = getAopTargetClassName(joinPoint);
		String methodName = getAopTargetMethodName(joinPoint);

		Object[] args = joinPoint.getArgs();

		log.info("■■{}#{} args:{}", clasName, methodName, args);

		Object result = joinPoint.proceed();

		log.info("■■{}#{} result:{}", clasName, methodName, result);

		return result;
	}

	private String getAopTargetClassName(JoinPoint joinPoint) {
		return joinPoint.getTarget().getClass().getSimpleName();
	}

	private String getAopTargetMethodName(JoinPoint joinPoint) {
		return joinPoint.getSignature().getName();
	}

}
