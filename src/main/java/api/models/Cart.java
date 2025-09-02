package api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Cart {
    private Integer id;
    private Integer userId;
    private List<CartItem> products;

    public Cart() { }

    public Cart(Integer id, Integer userId, List<CartItem> products) {
        this.id = id;
        this.userId = userId;
        this.products = products;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public List<CartItem> getProducts() { return products; }
    public void setProducts(List<CartItem> products) { this.products = products; }
}