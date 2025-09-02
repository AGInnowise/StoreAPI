package api.products;

import api.ProductsApi;
import api.models.Product;
import io.restassured.RestAssured;
import io.restassured.mapper.ObjectMapperType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

import static io.restassured.RestAssured.config;
import static io.restassured.config.ObjectMapperConfig.objectMapperConfig;
import static org.testng.Assert.*;

public class ProductsTest {

    private final ProductsApi api = new ProductsApi();

    @BeforeClass
    public void setUp() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        config = config().objectMapperConfig(
                objectMapperConfig().defaultObjectMapperType(ObjectMapperType.JACKSON_2)
        );
    }

    // GET /products
    @Test
    public void getAllProducts_returns200AndNonEmptyList() {
        List<Product> products = api.getAll();
        assertNotNull(products, "response body null");
        assertFalse(products.isEmpty(), "products list is empty");

        Product p = products.get(0);
        assertNotNull(p.getId(), "id");
        assertNotNull(p.getTitle(), "title");
        assertNotNull(p.getPrice(), "price");
        assertNotNull(p.getDescription(), "description");
        assertNotNull(p.getCategory(), "category");
        assertNotNull(p.getImage(), "image");
    }

    // GET /products/{id} 200
    @Test
    public void getSingleProduct_ok() {
        Product p = api.getOne(1, 200);
        assertEquals(p.getId(), Integer.valueOf(1));
        assertNotNull(p.getTitle());
    }

    // GET /products/{id} 404 (негатив)
    @Test
    public void getSingleProduct_notFound() {
        api.getOne(0000000, 404);
    }

    // POST /products (эхо-валидация)
    @Test
    public void createProduct_echoValidated() {
        Product req = new Product(
                null,
                "Test title",
                new BigDecimal("0.10"),
                "Test description",
                "test-category",
                "http://example.com"
        );

        Product created = api.create(req, 201);
        assertEquals(created.getTitle(), req.getTitle());
        assertEquals(created.getPrice(), req.getPrice());
        assertEquals(created.getDescription(), req.getDescription());
        assertEquals(created.getCategory(), req.getCategory());
        assertEquals(created.getImage(), req.getImage());
        assertNotNull(created.getId(), "id assigned");
    }

    // PUT /products/{id} (эхо-валидация)
    @Test
    public void updateProduct_echoValidated() {
        int id = 1;
        Product upd = new Product(
                id,
                "Updated",
                new BigDecimal("123.45"),
                "Updated desc",
                "updated-category",
                "http://example.com/updated.png"
        );
        Product updated = api.update(id, upd, 200);
        assertEquals(updated.getTitle(), upd.getTitle());
        assertEquals(updated.getPrice(), upd.getPrice());
        assertEquals(updated.getDescription(), upd.getDescription());
        assertEquals(updated.getCategory(), upd.getCategory());
        assertEquals(updated.getImage(), upd.getImage());
    }

    // DELETE /products/{id}
    @Test
    public void deleteProduct_ok() {
        api.delete(1, 200);
    }
}