package Task;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Task5 {

    @Test
    public void verifyGetPost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .body("userId", equalTo(1))
            .body("id", equalTo(1))
            .log().all();
    }
    
    
    
    
    @Test
    public void verifyCreatePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        String requestBody = "{\n"
                + "  \"title\": \"Automation Testing\",\n"
                + "  \"body\": \"Learning REST Assured with Java\",\n"
                + "  \"userId\": 1\n"
                + "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("Automation Testing"))
            .body("userId", equalTo(1))
            .body("id", equalTo(101))
            .log().all();
    }
    
    @Test
    public void verifyUpdatePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        String requestBody = "{\n"
                + "  \"id\": 1,\n"
                + "  \"title\": \"Updated Title\",\n"
                + "  \"body\": \"Updated body\",\n"
                + "  \"userId\": 1\n"
                + "}";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Title"))
            .log().all();
    }
    
    
    
    
    
    @Test
    public void verifyDeletePost() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200)
            .log().all();
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}