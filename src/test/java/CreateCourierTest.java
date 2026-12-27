import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.Courier;
import org.junit.After;
import org.junit.Test;

import static data.CourierData.*;
import static steps.CourierSteps.*;
import static org.hamcrest.Matchers.*;

public class CreateCourierTest extends BaseAPITest {

    @Test
    @DisplayName("Успешное создание нового курьера")
    @Description("Создание нового курьера со случайными логином и паролем," +
            "проверка кода ответа (201) и тела ответа {\"ok\": true}")
    public void testCreateCourierSuccess() {
        Courier courier = new Courier(LOGIN, PASSWORD, NAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(201)
                .and().body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Невозможность создать курьера с логином, который уже есть")
    @Description("Попытка создание двух курьеров с одинаковыми логинами," +
            "проверка кода ответа (409) и тела ответа " +
            "{\"message\": \"Этот логин уже используется\"}")
    public void testCreateCourierWithExistingLoginFail() {
        Courier courier = new Courier(LOGIN, PASSWORD, NAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(201);
        courier = new Courier(LOGIN, "01234567", "Иван");
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(409)
                .and().body("message", equalTo("Этот логин уже используется"));
    }

    @Test
    @DisplayName("Невозможность создать курьера без логина")
    @Description("Попытка создания курьера с логином null," +
            "проверка кода ответа (400) и тела ответа " +
            "{\"message\": \"Недостаточно данных для создания учетной записи\"}")
    public void testCreateCourierWithNullLoginFail() {
        Courier courier = new Courier(null, PASSWORD, NAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Невозможность создать курьера без пароля")
    @Description("Попытка создания курьера с паролем null," +
            "проверка кода ответа (400) и тела ответа " +
            "{\"message\": \"Недостаточно данных для создания учетной записи\"}")
    public void testCreateCourierWithNullPasswordFail() {
        Courier courier = new Courier(LOGIN, null, NAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Невозможность создать курьера без имени")
    @Description("Попытка создания курьера с именем null," +
            "проверка кода ответа (400) и тела ответа " +
            "{\"message\": \"Недостаточно данных для создания учетной записи\"}")
    public void testCreateCourierWithNullFirstNameFail() {
        Courier courier = new Courier(LOGIN, PASSWORD, null);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @After
    public void tearDown() {
        Courier courier = new Courier(LOGIN, PASSWORD);
        Integer id = loginCourier(courier)
                .then()
                .log().all()
                .extract().path("id");
        if (id!=null) {
            deleteCourier(id)
                    .then()
                    .log().all()
                    .statusCode(200);
        }
    }

}
