package ernest.travel_website_rewrite.services;

import ernest.travel_website_rewrite.dao.CartRepository;
import ernest.travel_website_rewrite.dto.Purchase;
import ernest.travel_website_rewrite.dto.PurchaseResponse;
import ernest.travel_website_rewrite.entities.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    private CartRepository cartRepository;

    @Autowired
    public CheckoutServiceImpl (CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // Retrieve the Customer, Cart, and CartItems from the dto package
        Customer customer = purchase.getCustomer();
        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        // Generate tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // Add the CartItems to the cart
        for( CartItem cartItem: cartItems){
            cart.add(cartItem);
        }

        // Associate the cart with the customer
        cart.setCustomer(customer);

        // Populate Cart with CartItems and StatusType (ordered)
        cart.setStatus(StatusType.ordered);

        // Save the cart to the repository
        cartRepository.save(cart);

        // Return a Response
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {

        // Generate a random UUID number (UUID version-4)
        // For Details see: https://en.wikipedia.org/wiki/Universally_unique_identifier
        return UUID.randomUUID().toString();
    }
}
