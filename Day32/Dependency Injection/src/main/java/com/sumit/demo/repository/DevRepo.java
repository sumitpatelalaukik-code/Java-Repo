package com.sumit.demo.repository;

import com.sumit.demo.model.Dev;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevRepo extends JpaRepository<Dev, Integer> {
}
