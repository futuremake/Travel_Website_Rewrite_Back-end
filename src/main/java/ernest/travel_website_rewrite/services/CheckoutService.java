package ernest.travel_website_rewrite.services;

import ernest.travel_website_rewrite.dto.Purchase;
import ernest.travel_website_rewrite.dto.PurchaseResponse;

public interface CheckoutService {

    PurchaseResponse placeOrder(Purchase purchase);
}
