package utils;

import com.github.javafaker.Faker;

public class FormData {
    private static final Faker faker = new Faker();

    public static String getFirstName() {

        return faker.name().firstName();
    }

    public static String getLastName() {

        return faker.name().lastName();
    }

    public static String getEmail() {

        return faker.internet().emailAddress();
    }

    public static String getMobileNum() {
        return faker.number().digits(10);
    }
    public static String getAddress() {
        return faker.address().fullAddress();
    }

    public static String getGender() {
        return faker.options().option("Male", "Female", "Other");
    }
}
