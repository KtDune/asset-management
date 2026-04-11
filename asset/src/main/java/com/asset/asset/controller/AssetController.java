package com.asset.asset.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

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
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.asset.asset.model.Asset;
import com.asset.asset.repo.AssetRepo;

@RestController
@RequestMapping("/api/asset")
public class AssetController {

	private final AssetRepo repo;

	public AssetController(AssetRepo repo) {
		this.repo = repo;
	}

	@Async
	@GetMapping
	public CompletableFuture<List<Asset>> getAllAssets() {
		return CompletableFuture.completedFuture(repo.findAll());
	}

	@Async
	@GetMapping("/{id}")
	public CompletableFuture<ResponseEntity<Asset>> getAssetById(@PathVariable Long id, WebRequest request) {
		Optional<Asset> asset = repo.findById(id);
		if (asset.isEmpty()) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

		Asset a = asset.get();
		return CompletableFuture.completedFuture(ResponseEntity.ok().body(a));
	}

	@Async
	@PostMapping
	public CompletableFuture<ResponseEntity<Asset>> createAsset(@RequestBody Asset asset) {
		Asset savedAsset = repo.save(asset);

		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedAsset.getId())
				.toUri();

		return CompletableFuture.completedFuture(ResponseEntity.created(location).body(savedAsset));
	}

	@Async
	@PutMapping("/{id}")
	public CompletableFuture<ResponseEntity<Asset>> updateAsset(@PathVariable Long id, @RequestBody Asset asset) {
		if (!id.equals(asset.getId())) {
			return CompletableFuture.completedFuture(ResponseEntity.badRequest().build());
		}

		if (!repo.existsById(id)) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

		Asset updatedAsset = repo.save(asset);
		return CompletableFuture.completedFuture(ResponseEntity.ok(updatedAsset));
	}

	@Async
	@DeleteMapping("/{id}")
	public CompletableFuture<ResponseEntity<Void>> deleteAsset(@PathVariable Long id) {
		if (!repo.existsById(id)) {
			return CompletableFuture.completedFuture(ResponseEntity.notFound().build());
		}

		repo.deleteById(id);
		return CompletableFuture.completedFuture(ResponseEntity.noContent().build());
	}

	@Async
	@DeleteMapping
	public CompletableFuture<ResponseEntity<Void>> deleteAllAssets() {
		repo.deleteAll();
		return CompletableFuture.completedFuture(ResponseEntity.noContent().build());
	}
}