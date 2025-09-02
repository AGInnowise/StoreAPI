package api.carts;

import api.CartsApi;
import api.models.Cart;
import api.models.CartItem;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.*;

public class CartsTest {

    private final CartsApi api = new CartsApi();

    @BeforeClass
    public void setUp() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    // GET /carts
    @Test
    public void getAllCarts_returns200AndNonEmptyList() {
        List<Cart> carts = api.getAll();
        assertNotNull(carts, "response body null");
        assertFalse(carts.isEmpty(), "carts list is empty");

        Cart c = carts.get(0);
        assertNotNull(c.getId(), "id");
        assertNotNull(c.getUserId(), "userId");
        assertNotNull(c.getProducts(), "products");
    }

    // GET /carts/{id} 200
    @Test
    public void getSingleCart_ok() {
        Cart c = api.getOne(1, 200);
        assertEquals(c.getId(), Integer.valueOf(1));
        assertNotNull(c.getUserId());
        assertNotNull(c.getProducts());
    }

    // GET /carts/{id} 404
    @Test
    public void getSingleCart_notFound() {
        api.getOne(999999, 404);
    }

    // POST /carts — эхо-валидация
    @Test
    public void createCart_echoValidated() {
        Cart req = new Cart(
                null,
                7,
                List.of(new CartItem(1, 2), new CartItem(2, 3))
        );

        Cart created = api.create(req, 201);
        assertNotNull(created.getId(), "id assigned");
        assertEquals(created.getUserId(), req.getUserId());
        assertNotNull(created.getProducts());
        assertEquals(created.getProducts().size(), req.getProducts().size());
        assertEquals(created.getProducts().get(0).getProductId(), req.getProducts().get(0).getProductId());
        assertEquals(created.getProducts().get(0).getQuantity(), req.getProducts().get(0).getQuantity());
    }

    // PUT /carts/{id} — эхо-валидация
    @Test
    public void updateCart_echoValidated() {
        int id = 1;
        Cart upd = new Cart(
                id,
                9,
                List.of(new CartItem(3, 1), new CartItem(4, 5))
        );

        Cart updated = api.update(id, upd, 200);
        assertEquals(updated.getUserId(), upd.getUserId());
        assertEquals(updated.getProducts().size(), upd.getProducts().size());
        assertEquals(updated.getProducts().get(1).getProductId(), upd.getProducts().get(1).getProductId());
        assertEquals(updated.getProducts().get(1).getQuantity(), upd.getProducts().get(1).getQuantity());
    }

    // DELETE /carts/{id}
    @Test
    public void deleteCart_ok() {
        api.delete(1, 200);
    }
}