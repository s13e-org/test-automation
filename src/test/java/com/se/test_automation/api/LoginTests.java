package com.se.test_automation.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.se.test_automation.BaseTest;
import com.se.test_automation.model.Login;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import io.restassured.http.ContentType;

import com.fasterxml.jackson.core.type.TypeReference;

@ExtendWith(SerenityJUnit5Extension.class)
public class LoginTests extends BaseTest{
    ObjectMapper mapper = new ObjectMapper();

    @Test
    void loginWithValidCredentials(){
        try {

            InputStream is = getClass().getClassLoader().getResourceAsStream("login.json");
            List<Login> scenarios = mapper.readValue(is, new TypeReference<List<Login>>() {
            });

            for (Login s : scenarios) {

                Map<String, Object> requestBody = new HashMap<>();
                requestBody.put("username", s.getUsername());
                requestBody.put("password", s.getPassword());

                SerenityRest.given()
                        .baseUri(BASE_URL)
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/login")
                        .then()
                        .statusCode(s.getExpectedStatus())
                        .body("message", equalTo(s.getExpectedMessage()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            fail("API call failed: " + e.getMessage());
        }
    }

}
