package com.deepak.user.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.user.model.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Long>{

    boolean existsByUserId(String userId);

    void deleteByUserId(String userId);

    UserEntity findByUserId(String userId);

}
