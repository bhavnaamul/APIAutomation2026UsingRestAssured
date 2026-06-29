package enterprisepck;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public abstract class BaseClient {

	private static final String BASE_URL = "https://restful-booker.herokuapp.com";

	protected Response post(String endpoint, Object payload) {

		return given()

				.baseUri(BASE_URL)

				.contentType(ContentType.JSON)

				.body(payload)

				.when()

				.post(endpoint)

				.then()

				.extract()

				.response();

	}

	protected Response get(String endpoint) {

		return given()

				.baseUri(BASE_URL)

				.when()

				.get(endpoint)

				.then()

				.extract()

				.response();

	}

}