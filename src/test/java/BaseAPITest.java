import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class BaseAPITest {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";
    }

}
