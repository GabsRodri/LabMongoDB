package com.example;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configura la raíz del servicio REST (JAX-RS).
 */
@ApplicationPath("/")
public class RestApplication extends Application {
    // No necesita código, solo define la raíz de los servicios REST.
}
