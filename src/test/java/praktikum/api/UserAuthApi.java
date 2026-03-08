package praktikum.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import praktikum.config.Config;
import praktikum.data.Login;
import praktikum.data.User;

import static io.restassured.RestAssured.given;

//HTTP-запросы: создание и удаление пользователя, чтобы авторизоваться на сайте
public class UserAuthApi {

   public UserAuthApi() {
        RestAssured.baseURI = Config.BASE_URL;
    }

    @Step("Создать пользователя через API, чтобы авторизоваться им на сайте")
    public Response registerUser(User user) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(user)
                .post(Config.REGISTER_ENDPOINT);
    }

    @Step("Авторизоваться через API для получения токена")
    public static Response loginUser(Login login) {
        return given()
                .filters(new AllureRestAssured())
                .contentType(ContentType.JSON)
                .body(login)
                .post(Config.LOGIN_ENDPOINT);
    }

    @Step("Удалить пользователя через API после выполнения теста")
    public Response deleteUser(String accessToken) {
        return given()
                .filters(new AllureRestAssured())
                .header("Authorization", accessToken)
                .delete(Config.USER_ENDPOINT);
    }


}
