package data;

import net.datafaker.Faker;

public class CourierData {

    static Faker faker = new Faker();
    public static final String LOGIN = faker.name().fullName() + "_" + System.currentTimeMillis();
    public static final String PASSWORD = faker.regexify("[0-9]{8}");
    public static final String NAME = "Влад";

    public static final String COURIER_ENDPOINT = "/api/v1/courier";

}
