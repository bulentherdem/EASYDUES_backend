package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.FeeType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeeTypeRepository extends JpaRepository<FeeType, Long> {
    List<FeeType> findByRecStatusCode(byte recStatusCode);
    
    
}
