package com.deepak.portifolio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.deepak.portifolio.model.AssetHolding;

public interface AssetHoldingRepository extends JpaRepository<AssetHolding,Long>{
   
}
