package in.yashTiwari.foodiesapi.Service;

import java.util.Collections;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;
import in.yashTiwari.foodiesapi.entity.UserEntity;
import in.yashTiwari.foodiesapi.repository.UserRepository;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class AppUserDetailsService implements UserDetailsService{

	private final UserRepository userRepository;
	
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		UserEntity user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		
		return new User(user.getEmail(), user.getPassword(), Collections.emptyList());
	}

}
