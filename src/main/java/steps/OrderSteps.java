package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Order;

import static data.OrderData.ORDER_ENDPOINT;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Отправить POST-запрос на создание заказа")
    public static Response createOrder(Order order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(ORDER_ENDPOINT);
    }

    @Step("Отправить GET-запрос на получение списка заказов")
    public static Response getOrdersList() {
        return given()
                .log().all()
                .get(ORDER_ENDPOINT);
    }

    @Step("Отправить PUT-запрос на отмену заказа")
    public static Response cancelOrder(int track) {
        return given()
                .log().all()
                .queryParam("track", track)
                .put(ORDER_ENDPOINT + "/cancel");
    }

}
