package api;

import api.models.Cart;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class CartsApi {
    private final String baseUrl;

    public CartsApi() { this("https://fakestoreapi.com"); }
    public CartsApi(String baseUrl) { this.baseUrl = baseUrl; }

    public List<Cart> getAll() {
        return given()
                .baseUri(baseUrl)
                .accept(ContentType.JSON)
                .when().get("/carts")
                .then().statusCode(200)
                .extract().as(new TypeRef<>() {});
    }

    public Cart getOne(int id, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .accept(ContentType.JSON)
                .when().get("/carts/{id}", id);
        r.then().statusCode(expectedStatus);
        return expectedStatus == 200 ? r.as(Cart.class) : null;
    }

    public Cart create(Cart body, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body, ObjectMapperType.JACKSON_2)
                .when().post("/carts");
        r.then().statusCode(expectedStatus);
        return (expectedStatus == 200 || expectedStatus == 201) ? r.as(Cart.class) : null;
    }

    public Cart update(int id, Cart body, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body, ObjectMapperType.JACKSON_2)
                .when().put("/carts/{id}", id);
        r.then().statusCode(expectedStatus);
        return expectedStatus == 200 ? r.as(Cart.class) : null;
    }

    public void delete(int id, int expectedStatus) {
        given()
                .baseUri(baseUrl)
                .when().delete("/carts/{id}", id)
                .then().statusCode(expectedStatus);
    }
}