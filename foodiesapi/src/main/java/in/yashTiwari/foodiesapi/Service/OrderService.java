package in.yashTiwari.foodiesapi.Service;

import java.util.List;
import java.util.Map;

import com.razorpay.RazorpayException;

import in.yashTiwari.foodiesapi.io.OrderRequest;
import in.yashTiwari.foodiesapi.io.OrderResponse;

public interface OrderService {
	OrderResponse createOrderWithPayment(OrderRequest request) throws RazorpayException;
	
	void verifyPayment(Map<String, String> paymentData, String status); 
		
	List<OrderResponse> getUsersOrders();
	
	void removeOrder(String orderId);
	
	List<OrderResponse> getOrdersOfAllUsers();
	
	void updateOrderStatus(String orderId, String status);
	
}	