package services;

import constants.Routes;
import io.restassured.response.Response;
import models.User;
import specifications.RequestSpecBuilderUtil;
import specifications.ResponseSpecBuilderUtil;

import static io.restassured.RestAssured.given;

public class UserService {

    public static Response getUserById(int userId) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .pathParam("id", userId)
        .when()
                .get(Routes.GET_USER)
        .then()
                .spec(ResponseSpecBuilderUtil.getResponseSpec())
                .extract().response();
    }

    public static Response createUser(User user) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .body(user)
        .when()
                .post(Routes.CREATE_USER)
        .then()
                .statusCode(201)
                .extract().response();
    }

    public static Response getUsersList() {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
        .when()
                .get(Routes.GET_USERS_LIST)
        .then()
                .spec(ResponseSpecBuilderUtil.getResponseSpec())
                .extract().response();
    }
}