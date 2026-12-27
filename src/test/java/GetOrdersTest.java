import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static steps.OrderSteps.*;
import static org.hamcrest.Matchers.*;

public class GetOrdersTest extends BaseAPITest {

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Отправка запроса на получение списка заказов, " +
            "проверка кода ответа (200) и проверка, что значение " +
            "параметра orders в теле ответа является непустым списком")
    public void testGetOrdersSuccess() {
        getOrdersList()
                .then()
                .log().all()
                .statusCode(200)
                .and().body("orders", hasSize(greaterThan(0)));
    }

}
