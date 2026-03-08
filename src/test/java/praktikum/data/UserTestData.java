package praktikum.data;

import org.apache.commons.lang3.RandomStringUtils;

public class UserTestData {

    public static User getRandomUser() {
        return new User(
                RandomStringUtils.randomAlphabetic(8) + "@test.com",
                RandomStringUtils.randomAlphabetic(6),
                RandomStringUtils.randomAlphabetic(8));
    }
}