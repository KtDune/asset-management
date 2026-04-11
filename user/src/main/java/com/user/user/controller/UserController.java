package com.user.user.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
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

import feign.FeignException;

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

	@Async
	@GetMapping
	public CompletableFuture<List<UserResponse>> getAllUsers() {
		List<User> userList = repo.findAll();
		List<UserResponse> userResponseList = new ArrayList<>();

		for (User u : userList) {
			Long assetId = u.getAssetId();
			Asset a = client.getAssetById(assetId);

			userResponseList.add(new UserResponse(u, a));
		}

		return CompletableFuture.completedFuture(userResponseList);
	}

	@Async
	@GetMapping("/{id}")
	public CompletableFuture<ResponseEntity<UserResponse>> getUserById(@PathVariable Long id) {
		Optional<User> user = repo.findById(id);
		if (user.isEmpty()) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

		User u = user.get();
		UserResponse userResponse = new UserResponse(u, client.getAssetById(u.getAssetId()));
		return CompletableFuture.completedFuture(ResponseEntity.ok().body(userResponse));
	}

	@Async
	public CompletableFuture<ResponseEntity<UserResponse>> saveUser(User user, ServletUriComponentsBuilder builder) {
		try {
			User savedUser = repo.save(user);

			URI location = builder.path("/{id}").buildAndExpand(savedUser.getId()).toUri();

			Asset a = client.getAssetById(savedUser.getAssetId());
			UserResponse ur = new UserResponse(savedUser, a);
			return CompletableFuture.completedFuture(ResponseEntity.created(location).body(ur));
		} catch (FeignException.NotFound e) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}
	}

	@PostMapping
	public CompletableFuture<ResponseEntity<UserResponse>> createUser(@RequestBody User user) {
		ServletUriComponentsBuilder builder = ServletUriComponentsBuilder.fromCurrentRequest();

		return saveUser(user, builder);
	}

	@Async
	@PutMapping("/{id}")
	public CompletableFuture<ResponseEntity<UserResponse>> updateUser(@PathVariable Long id, @RequestBody User user) {

		try {
			if (!id.equals(user.getId())) {
				return CompletableFuture.completedFuture(ResponseEntity.badRequest().build());
			}

			if (!repo.existsById(id)) {
				return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
			}

			User updatedUser = repo.save(user);
			UserResponse ur = new UserResponse(updatedUser, client.getAssetById(updatedUser.getAssetId()));
			return CompletableFuture.completedFuture(ResponseEntity.ok(ur));
		} catch (FeignException.NotFound e) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

	}

	@DeleteMapping("/{id}")
	public CompletableFuture<ResponseEntity<Void>> deleteUser(@PathVariable Long id) {
		if (!repo.existsById(id)) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

		repo.deleteById(id);
		return CompletableFuture.completedFuture(ResponseEntity.noContent().build());
	}

	@DeleteMapping
	public CompletableFuture<ResponseEntity<Void>> deleteAllUsers() {
		repo.deleteAll();
		return CompletableFuture.completedFuture(ResponseEntity.noContent().build());
	}
}