//package com.denuncias.demo.config;
//
//import io.swagger.v3.oas.models.Components;
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.info.Info;
//import io.swagger.v3.oas.models.security.SecurityRequirement;
//import io.swagger.v3.oas.models.security.SecurityScheme;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@ExtendWith(MockitoExtension.class)
//class SwaggerConfigTest {
//
//    @Test
//    void testApiInfoBean() {
//        // Arrange: Create a Spring context and register the SwaggerConfig class
//        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SwaggerConfig.class);
//
//        OpenAPI openAPI = context.getBean(OpenAPI.class);
//
//        // Assert: Verify the OpenAPI bean properties
//        assertNotNull(openAPI);
//        assertNotNull(openAPI.getInfo());
//        assertEquals("API de Denúncias", openAPI.getInfo().getTitle());
//        assertEquals("Rotas públicas e administrativas", openAPI.getInfo().getDescription());
//        assertEquals("1.0.0", openAPI.getInfo().getVersion());
//
//        assertNotNull(openAPI.getSecurity());
//        assertFalse(openAPI.getSecurity().isEmpty());
//        assertTrue(openAPI.getSecurity().get(0).containsKey("bearerAuth"));
//
//        Components components = openAPI.getComponents();
//        assertNotNull(components);
//        SecurityScheme securityScheme = components.getSecuritySchemes().get("bearerAuth");
//        assertNotNull(securityScheme);
//        assertEquals("Authorization", securityScheme.getName());
//        assertEquals(SecurityScheme.Type.HTTP, securityScheme.getType());
//        assertEquals("bearer", securityScheme.getScheme());
//        assertEquals("JWT", securityScheme.getBearerFormat());
//
//        // Close the context
//        context.close();
//    }
//}