package in.rethikraj;

import io.github.cdimascio.dotenv.Dotenv;

public class Config {
    private static final Dotenv dotenv = Dotenv.load();

    public static final String DB_URL = dotenv.get("DATABASE_URL");
    public static final String DB_USERNAME = dotenv.get("DATABASE_USERNAME");
    public static final String DB_PASSWORD = dotenv.get("DATABASE_PASSWORD");
}
