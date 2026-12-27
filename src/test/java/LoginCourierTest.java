import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.Courier;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static data.CourierData.*;
import static steps.CourierSteps.*;
import static org.hamcrest.Matchers.*;

public class LoginCourierTest extends BaseAPITest {

    private static Courier courier;

    @BeforeClass
    public static void initCreateCourier() {
        courier = new Courier(LOGIN, PASSWORD, NAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(201);
        courier = new Courier(LOGIN, PASSWORD);
    }

    @Test
    @DisplayName("Успешная авторизация существующего курьера")
    @Description("Авторизация созданного курьера по его логину и паролю," +
            "проверка кода ответа (200) и получение id в теле ответа")
    public void testAuthorizeExistingCourierSuccess() {
        loginCourier(courier)
                .then()
                .log().all()
                .statusCode(200)
                .and().body("id", notNullValue());
    }

    @Test
    @DisplayName("Невозможность авторизовать курьера с несуществующим логином")
    @Description("Попытка авторизации курьера с измененным логином" +
            "проверка кода ответа (404) и тела ответа " +
            "{\"message\": \"Учетная запись не найдена\"}")
    public void testAuthorizeCourierWithNonexistingLoginFail() {
        Courier courierWrongLogin = new Courier("A"+LOGIN, PASSWORD);
        loginCourier(courierWrongLogin)
                .then()
                .log().all()
                .statusCode(404)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Невозможность авторизовать курьера с неверным паролем")
    @Description("Попытка авторизации курьера с неверным паролем" +
            "проверка кода ответа (404) и тела ответа " +
            "{\"message\": \"Учетная запись не найдена\"}")
    public void testAuthorizeCourierWithWrongPasswordFail() {
        Courier courierWrongPassword = new Courier(LOGIN, PASSWORD+"3");
        loginCourier(courierWrongPassword)
                .then()
                .log().all()
                .statusCode(404)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Невозможность авторизовать курьера без логина")
    @Description("Попытка авторизации курьера с логином null," +
            "проверка кода ответа (400) и тела ответа " +
            "{\"message\": \"Недостаточно данных для входа\"}")
    public void testAuthorizeCourierWithNullLoginFail() {
        Courier courierNullLogin = new Courier(null, PASSWORD);
        loginCourier(courierNullLogin)
                .then()
                .log().all()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Невозможность авторизовать курьера без пароля")
    @Description("Попытка авторизации курьера с паролем null," +
            "проверка кода ответа (400) и тела ответа " +
            "{\"message\": \"Недостаточно данных для входа\"}")
    public void testAuthorizeCourierWithNullPasswordFail() {
        Courier courierNullPassword = new Courier(LOGIN, null);
        loginCourier(courierNullPassword)
                .then()
                .log().all()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @AfterClass
    public static void tearDown() {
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
