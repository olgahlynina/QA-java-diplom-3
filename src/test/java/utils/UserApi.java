package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {
    static {
        RestAssured.baseURI = "https://stellarburgers.nomoreparties.site/api";
    }

    public static void createUser(String email, String password, String name) {
        given()
                .header("Content-type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}",
                        email, password, name))
                .post("/auth/register");
    }

    public static String getAccessToken(String email, String password) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password))
                .post("/auth/login");

        return response.jsonPath().getString("accessToken");
    }

    public static void deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) return;

        given()
                .header("Authorization", accessToken)
                .delete("/auth/user");
    }
}

