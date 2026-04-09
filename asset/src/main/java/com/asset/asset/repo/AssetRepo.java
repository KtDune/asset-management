package com.asset.asset.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.asset.asset.model.Asset;

public interface AssetRepo extends JpaRepository<Asset, Long> {

}
