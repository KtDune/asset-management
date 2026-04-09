package com.user.user.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.user.user.asset.Asset;
import com.user.user.asset.AssetClient;
import com.user.user.model.User;
import com.user.user.model.UserResponse;
import com.user.user.repo.UserRepo;

@RestController
@RequestMapping("/api/user")
public class UserController {

	private final UserRepo repo;
	private AssetClient client;

	@Autowired
	public UserController(UserRepo repo, AssetClient client) {
		this.repo = repo;
		this.client = client;
	}

	@GetMapping
	public List<User> getAllUsers() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
		Optional<User> user = repo.findById(id);
		if (user.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		User u = user.get();
		Asset asset = client.getAssetById(u.getId());
		return ResponseEntity.ok(new UserResponse(u, asset));
	}

	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {
		User savedUser = repo.save(user);

		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedUser.getId())
				.toUri();

		return ResponseEntity.created(location).body(savedUser);
	}

	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {

		if (!id.equals(user.getId())) {
			return ResponseEntity.badRequest().build();
		}

		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		User updatedUser = repo.save(user);
		return ResponseEntity.ok(updatedUser);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteAllUsers() {
		repo.deleteAll();
		return ResponseEntity.noContent().build();
	}
}