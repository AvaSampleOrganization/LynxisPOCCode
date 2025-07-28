package utils;


import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TokenGenerator {
    private ConfigLoader configLoader;

    public TokenGenerator(ConfigLoader configLoader) {
        this.configLoader = configLoader;
    }

    public String getBearerToken() {
        return configLoader.getProperty("truckertools.bearerToken");
    }
}