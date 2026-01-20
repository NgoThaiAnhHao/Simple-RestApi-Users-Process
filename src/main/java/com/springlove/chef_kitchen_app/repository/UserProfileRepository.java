package com.springlove.chef_kitchen_app.repository;

import com.springlove.chef_kitchen_app.entity.UserProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfileEntity, Integer> {
    UserProfileEntity findUserProfileEntitiesById(Integer id);
}
