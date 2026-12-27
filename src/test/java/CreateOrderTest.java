import io.qameta.allure.Allure;
import io.restassured.response.Response;
import model.Order;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static data.OrderData.*;
import static org.hamcrest.Matchers.*;
import static steps.OrderSteps.*;

@RunWith(Parameterized.class)
public class CreateOrderTest {

    private Integer track;

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final int rentTime;
    private final String deliveryDate;
    private final String comment;
    private final List<String> color;

    public CreateOrderTest(String firstName, String lastName, String address,
                           String metroStation, String phone, int rentTime,
                           String deliveryDate, String comment, List<String> color) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentTime = rentTime;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
        this.color = color;
    }

    @Parameterized.Parameters
    public static Object[][] getColor() {
        return new Object[][] {
                {FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME,
                        DELIVERY_DATE, COMMENT, List.of(COLOR_BLACK, COLOR_GREY)},
                {FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME,
                        DELIVERY_DATE, COMMENT, List.of(COLOR_BLACK)},
                {FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME,
                        DELIVERY_DATE, COMMENT, List.of(COLOR_GREY)},
                {FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME,
                        DELIVERY_DATE, COMMENT, null}};
    }

    @Test
    public void testCreateOrderSuccess() {
        Allure.getLifecycle().updateTestCase(t -> t.setName(
                "Успешное создание заказа, color = " + color));
        Allure.description("Создание заказа с параметром color = " +
                color + ", проверка кода ответа (201) и получение track в теле ответа");
        Order order = new Order(firstName, lastName, address, metroStation,
                phone, rentTime, deliveryDate, comment, color);
        Response response = createOrder(order);
        response.then()
                .log().all()
                .statusCode(201)
                .and().body("track", notNullValue());
        track = response.then()
                .extract().path("track");
    }

    @After
    public void tearDown() {
        if (track!=null) {
            cancelOrder(track)
                    .then()
                    .log().all()
                    .statusCode(200);
        }
    }

}
