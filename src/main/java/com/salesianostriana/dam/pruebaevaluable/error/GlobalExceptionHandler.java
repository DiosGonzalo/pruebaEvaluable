package com.salesianostriana.dam.pruebaevaluable.error;

import ch.qos.logback.core.net.SocketConnector;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public interface GlobalExceptionHandler extends SocketConnector.ExceptionHandler {
    @Autowired
    MuseoException museoException;
}
