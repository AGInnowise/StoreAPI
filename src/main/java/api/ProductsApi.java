package api;

import api.models.Product;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ProductsApi {
    private final String baseUrl;

    public ProductsApi() {
        this("https://fakestoreapi.com"); // из скрина
    }
    public ProductsApi(String baseUrl) { this.baseUrl = baseUrl; }

    public List<Product> getAll() {
        return given()
                .baseUri(baseUrl)
                .accept(ContentType.JSON)
                .when().get("/products")
                .then().statusCode(200)
                .extract().as(new TypeRef<List<Product>>() {});
    }

    public Product getOne(int id, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .accept(ContentType.JSON)
                .when().get("/products/{id}", id);
        r.then().statusCode(expectedStatus);
        return expectedStatus == 200 ? r.as(Product.class) : null;
    }

    public Product create(Product body, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body)
                .when().post("/products");
        r.then().statusCode(expectedStatus);
        return (expectedStatus == 200 || expectedStatus == 201) ? r.as(Product.class) : null;
    }

    public Product update(int id, Product body, int expectedStatus) {
        Response r = given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/products/{id}", id);
        r.then().statusCode(expectedStatus);
        return expectedStatus == 200 ? r.as(Product.class) : null;
    }

    public void delete(int id, int expectedStatus) {
        given()
                .baseUri(baseUrl)
                .when().delete("/products/{id}", id)
                .then().statusCode(expectedStatus);
    }
}