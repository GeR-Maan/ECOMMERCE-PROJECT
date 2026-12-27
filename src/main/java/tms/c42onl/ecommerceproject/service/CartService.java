package tms.c42onl.ecommerceproject.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tms.c42onl.ecommerceproject.Exception.CartNotFoundException;
import tms.c42onl.ecommerceproject.dao.CartDAO;
import tms.c42onl.ecommerceproject.entity.Cart;
import tms.c42onl.ecommerceproject.entity.CartItem;
import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartService {

    @Autowired
    private CartDAO cartDAO;

    public List<CartItem> findAll(Cart cart) {
        if(cart == null)
            throw new IllegalArgumentException("Cart is null");

        if(cartDAO.findById(cart.getId()).isEmpty()){
            throw new CartNotFoundException("Корзина не найдена");
        }
        return cartDAO.findAll(cart.getId());
    }

    public void addCartItem(Long productId, User user) {
        if(productId == null || user == null) {
            throw new IllegalArgumentException("Product or User is null");
        }

        Optional<Product> productById = cartDAO.findProductById(productId);
        if(productById.isEmpty()){
            throw new CartNotFoundException("Продукт не найден");
        }

        Optional<CartItem> existingItem = cartDAO.findItemByProduct(user.getCart().getId(), productId);
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + 1);
        } else {
            Product product = productById.get();
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setCart(user.getCart());
            cartDAO.saveCart(item);
        }
    }

    public void deleteCartItem(Long id, Long cartId) {
        Optional<CartItem> itemById = cartDAO.findItemById(id, cartId);
        if(itemById.isEmpty()){
            throw new CartNotFoundException("Этот товар отсутствует в корзине");
        }
        cartDAO.removeCart(itemById.get());
    }

}
