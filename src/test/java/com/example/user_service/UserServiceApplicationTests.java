package com.example.user_service;

import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
class UserServiceApplicationTests {

	@Autowired
	private UserRepository userRepository;

	@Test
	void shouldSaveUser() {
		User user = new User();
		user.setName("test");

		User saved = userRepository.save(user);

		Assertions.assertNotNull(saved.getId());
		Assertions.assertEquals("test", saved.getName());
	}

	@Test
	void shouldFindUserById() {
		User user = new User();
		user.setName("test");

		User saved = userRepository.save(user);

		Optional<User> found = userRepository.findById(saved.getId());

		Assertions.assertTrue(found.isPresent());
		Assertions.assertEquals("test", found.get().getName());
	}
}
