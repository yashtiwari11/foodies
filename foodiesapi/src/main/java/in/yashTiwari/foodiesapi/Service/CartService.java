package in.yashTiwari.foodiesapi.Service;

import in.yashTiwari.foodiesapi.io.CartRequest;
import in.yashTiwari.foodiesapi.io.CartResponse;

public interface CartService {

	
	CartResponse addToCart(CartRequest request);
		 
	CartResponse getCart();
	
	void clearCart();
	
	CartResponse removeFromCart(CartRequest cartRequest);  
}
