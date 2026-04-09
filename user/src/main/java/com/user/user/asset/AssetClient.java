package com.user.user.asset;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="asset", url="${asset.url}")
public interface AssetClient {
	
	@GetMapping("/api/asset/{assetId}")
	Asset getAssetById(@PathVariable Long assetId);

}

