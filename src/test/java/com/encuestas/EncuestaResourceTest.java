package com.encuestas;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

@QuarkusTest
class EncuestaResourceTest {

    @Test
    void testGetAll() {
        given()
          .when().get("/encuestas")
          .then()
             .statusCode(200); // ✅ Solo valida que el endpoint responde
    }
}
