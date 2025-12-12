package in.yashTiwari.foodiesapi.Service;

import in.yashTiwari.foodiesapi.io.UserRequest;
import in.yashTiwari.foodiesapi.io.UserResponse;

public interface UserService {

	UserResponse registerUser(UserRequest request);
	
	String findByUserId();
	
//	String findByUserEmail(); // <-- NEW
//	String findByUserPhone(); // <-- NEW
}
