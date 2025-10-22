package com.appdev.thedavelopers.abatayog5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.appdev.thedavelopers.abatayog5.entity.QueueStatusEntity;

@Repository
public interface QueueStatusRepository extends JpaRepository<QueueStatusEntity, Integer> {

}
