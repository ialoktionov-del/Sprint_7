package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Courier;

import static data.CourierData.*;
import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Отправить POST-запрос на создание курьера")
    public static Response createCourier(Courier courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_ENDPOINT);
    }

    @Step("Отправить POST-запрос на авторизацию курьера")
    public static Response loginCourier(Courier courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_ENDPOINT + "/login");
    }

    @Step("Отправить DELETE-запрос на удаление курьера")
    public static Response deleteCourier(int id) {
        return given()
                .log().all()
                .delete(COURIER_ENDPOINT + "/" + id);
    }

}
