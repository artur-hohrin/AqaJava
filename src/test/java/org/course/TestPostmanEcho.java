package org.course;

import io.qameta.allure.Description;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class TestPostmanEcho {
    @BeforeAll
    public static void setUp(){
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    @Description("Проверка метода GET")
    public void testGet(){
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
        .when()
                .get("/get")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    @Description("Проверка метода POST с обычным текстом")
    public void testPostRawText(){
        String requestBody = "\"test\": \"value\"";

        given()
                .contentType("text/plain").body(requestBody)
        .when()
                .post("/post")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("data", containsString(requestBody))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }

    @Test
    @Description("Проверка метода POST с \"таблицей\"")
    public void testPostFromData(){
        given()
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
        .when()
                .post("/post")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }

    @Test
    @Description("Проверка метода PUT")
    public void testPut(){
        String requestBody = "This is expected to be sent back as part of response body.";

        given()
                .contentType("text/plain")
                .body(requestBody)
        .when()
                .put("/put")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("data", containsString(requestBody))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/put"));
    }

    @Test
    @Description("Проверка метода PATCH")
    public void testPatch(){
        String requestBody = "This is expected to be sent back as part of response body.";

        given()
                .contentType("text/plain")
                .body(requestBody)
        .when()
                .patch("/patch")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("data", containsString(requestBody))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/patch"));
    }

    @Test
    @Description("Проверка метода DELETE")
    public void testDelete(){
        String requestBody = "This is expected to be sent back as part of response body.";

        given()
                .contentType("text/plain")
                .body(requestBody)
        .when()
                .delete("/delete")
        .then()
                .log()
                .body()
                .statusCode(200)
                .contentType("application/JSON")
                .body("data", containsString(requestBody))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.x-forwarded-proto", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/delete"));
    }
}
