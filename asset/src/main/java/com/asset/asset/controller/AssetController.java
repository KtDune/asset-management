package com.asset.asset.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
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

	@GetMapping
	public List<Asset> getAllAssets() {
		return repo.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Asset> getAssetById(@PathVariable Long id, WebRequest request) {
		// Fetch the resource first to get its version
		Optional<Asset> asset = repo.findById(id);
		if (asset.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().body(asset.get());
	}

	@PostMapping
	public ResponseEntity<Asset> createAsset(@RequestBody Asset asset) {
		Asset savedAsset = repo.save(asset);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savedAsset.getId())
				.toUri();

		return ResponseEntity.created(location).body(savedAsset);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Asset> updateAsset(@PathVariable Long id, @RequestBody Asset asset) {

		if (!id.equals(asset.getId())) {
			return ResponseEntity.badRequest().build();
		}

		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		Asset updatedAsset = repo.save(asset);
		return ResponseEntity.ok(updatedAsset);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
		if (!repo.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteAllAssets() {
		repo.deleteAll();
		return ResponseEntity.noContent().build();
	}
}