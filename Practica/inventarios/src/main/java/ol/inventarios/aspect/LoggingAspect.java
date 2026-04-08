package ol.inventarios.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import ol.inventarios.entity.LogApi;
import ol.inventarios.repository.LogRepository;
import jakarta.servlet.http.HttpServletResponse;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final LogRepository logApiRepository;
    private final ObjectMapper objectMapper;
    private final HttpServletRequest request;
    private final HttpServletResponse response;

    @Around("execution(* ol.inventarios.controller..*(..))")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {

        String traceId = UUID.randomUUID().toString();
        response.setHeader("X-Trace-Id", traceId);
        String uri = request.getRequestURI();

        Object response = null;
        String status = "200";

        if (response instanceof ResponseEntity<?> responseEntity) {
            status = String.valueOf(responseEntity.getStatusCode().value());
        }
        try {
            response = joinPoint.proceed();
            return response;

        } catch (Exception ex) {
            status = "500";
            throw ex;

        } finally {

            LogApi log = LogApi.builder()
                    .traceId(traceId)
                    .uri(uri)
                    .requestBody(getRequestBody(joinPoint))
                    .responseBody(getResponseBody(response))
                    .responseStatus(status)
                    .timeString(LocalDateTime.now().toString())
                    .build();

            logApiRepository.save(log);
        }
    }

    private String getRequestBody(ProceedingJoinPoint joinPoint) {
        try {
            return objectMapper.writeValueAsString(joinPoint.getArgs());
        } catch (Exception e) {
            return "error parsing request";
        }
    }

    private String getResponseBody(Object response) {
        try {
            return objectMapper.writeValueAsString(response);
        } catch (Exception e) {
            return "error parsing response";
        }
    }
}