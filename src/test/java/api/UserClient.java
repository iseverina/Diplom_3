package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.User;

import static io.restassured.RestAssured.given;

public class UserClient {
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String DELETE_USER_PATH = "/api/auth/user";
    private static final String LOGIN_PATH = "/api/auth/login";

    @Step("Создание юзера")
    public Response create(User user) {
        return given()
                .spec(BaseConfig.baseSpec())
                .body(user)
                .when()
                .post(REGISTER_PATH);
    }

    @Step("Удаление юзера")
    public Response delete(String accessToken) {
        return given()
                .spec(BaseConfig.baseSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(DELETE_USER_PATH);
    }

    @Step("Авторизация пользователя")
    public Response login(User user) {
        return given()
                .spec(BaseConfig.baseSpec())
                .body(user)
                .when()
                .post(LOGIN_PATH);
    }
}
