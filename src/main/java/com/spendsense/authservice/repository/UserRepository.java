package com.spendsense.authservice.repository;

import com.spendsense.authservice.entity.UserEntity;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
	//Optional<UserEntity> findByPhoneNumber(String phoneNumber);
	boolean existsByPhoneNumber(String phoneNumber);

}
