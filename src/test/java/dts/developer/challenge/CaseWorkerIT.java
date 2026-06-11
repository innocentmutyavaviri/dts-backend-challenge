package dts.developer.challenge;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import io.restassured.RestAssured;
import java.util.UUID;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@ActiveProfiles("test")
public class CaseWorkerIT {

  @ServiceConnection @Container
  static PostgreSQLContainer postgreSQLContainer = new PostgreSQLContainer("postgres");

  @LocalServerPort private Integer port;

  @BeforeEach
  void setup() {
    RestAssured.baseURI = "http://localhost";
    RestAssured.port = port;
  }

  static {
    postgreSQLContainer.start();
  }

  @Test
  void shouldCreateCareWork() {
    String requestBody =
        """
            {
                "title":"test",
                "description": "test new case work",
                "dueDate": "01-06-2026"
            }
        """;

    var responseBodyString =
        RestAssured.given()
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/api/caseworkers")
            .then()
            .statusCode(200)
            .body("caseNumber", Matchers.notNullValue())
            .body("title", Matchers.equalTo("test"))
            .body("description", Matchers.equalTo("test new case work"));
  }

  @Test
  void shouldfetchCaseWorkById() {
    String requestBody =
        """
            {
                "title":"test2",
                "description": "test second case work",
                "dueDate": "02-06-2026"
            }
        """;

    var responseBodyString =
        RestAssured.given()
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/api/caseworkers")
            .then()
            .statusCode(200)
            .extract()
            .response();

    var searchId = responseBodyString.jsonPath().getUUID("caseNumber");

    RestAssured.given()
        .contentType("application/json")
        .when()
        .get("/api/caseworkers/{id}", searchId)
        .then()
        .statusCode(200)
        .body("caseNumber", Matchers.equalTo(searchId.toString()))
        .body("title", Matchers.equalTo("test2"))
        .body("description", Matchers.equalTo("test second case work"))
        // .body("dueDate", Matchers.equalTo("02-06-2026"))
        .body("status", Matchers.equalTo("PENDING"));
  }

  @Test
  void shouldReturn404WhenCaseWorkNotFound() {
    var caseId = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    RestAssured.given()
        .contentType("application/json")
        .when()
        .get("/api/caseworkers/{id}", caseId)
        .then()
        .statusCode(404);
  }

  @Test
  void shouldUpdateCaseWork() {
    String requestBody =
        """
            {
                "title":"test3",
                "description": "test third case work",
                "dueDate": "03-06-2026"
            }
        """;

    var responseBodyString =
        RestAssured.given()
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/api/caseworkers")
            .then()
            .statusCode(200)
            .extract()
            .response();

    var searchId = responseBodyString.jsonPath().getUUID("caseNumber");

    String updateRequestBody =
        """
            {
                "title":"updated test3",
                "description": "updated test third case work",
                "dueDate": "04-06-2026",
                "status": "IN_PROGRESS"
            }
        """;

    var response =
        RestAssured.given()
            .contentType("application/json")
            .body(updateRequestBody)
            .when()
            .put("/api/caseworkers/{id}", searchId)
            .then()
            .statusCode(201)
            .extract()
            .body()
            .asString();

    assertThat(response).isEqualTo("Case Work Successfully Created!");
  }

  @Test
  void shouldDeleteCaseWork() {
    String requestBody =
        """
            {
                "title":"test4",
                "description": "test fourth case work",
                "dueDate": "04-06-2026"
            }
        """;

    var responseBodyString =
        RestAssured.given()
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/api/caseworkers")
            .then()
            .statusCode(200)
            .extract()
            .response();

    var searchId = responseBodyString.jsonPath().getUUID("caseNumber");

    var deleteResponse =
        RestAssured.given()
            .contentType("application/json")
            .when()
            .delete("/api/caseworkers/{id}", searchId)
            .then()
            .statusCode(204)
            .extract()
            .body()
            .asString();

    assertThat(deleteResponse).isEmpty();

    RestAssured.given()
        .contentType("application/json")
        .when()
        .get("/api/caseworkers/{id}", searchId)
        .then()
        .statusCode(404);
  }

  @Test
  void shouldGetAllCaseWorks() {
    String requestBody =
        """
                {
                    "title":"test4",
                    "description": "test fourth case work",
                    "dueDate": "04-06-2026"
                }
            """;

    RestAssured.given()
        .contentType("application/json")
        .body(requestBody)
        .when()
        .post("/api/caseworkers")
        .then()
        .statusCode(200)
        .body("caseNumber", Matchers.notNullValue())
        .body("title", Matchers.equalTo("test4"))
        .body("description", Matchers.equalTo("test fourth case work"));

    String responseBody =
        RestAssured.given()
            .contentType("application/json")
            .when()
            .get("/api/caseworkers")
            .then()
            .statusCode(200)
            .extract()
            .response()
            .asString();

    assertThat(responseBody).isInstanceOf(String.class).contains("[");
  }
}
