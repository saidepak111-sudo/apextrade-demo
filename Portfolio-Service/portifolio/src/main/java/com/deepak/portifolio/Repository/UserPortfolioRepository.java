package com.deepak.portifolio.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.deepak.portifolio.model.UserPortfolio;

public interface UserPortfolioRepository  extends JpaRepository<UserPortfolio,Long> {
  @Query(value = "SELECT * FROM user_portfolios u WHERE u.user_id = :userId", nativeQuery = true)
    Optional<UserPortfolio> findByUserId (String userId);
      boolean existsByUserId (String userId);
}
