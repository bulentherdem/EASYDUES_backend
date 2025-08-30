package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApartmentRepository extends JpaRepository<Apartment, Long> {
    List<Apartment> findByRecStatusCode(byte recStatusCode);
}
