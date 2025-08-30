package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.UnitOwner;
import com.easyapps.easydues.model.UnitTenant;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing UnitTenant entities.
 * Extends JpaRepository to provide CRUD operations and query methods.
 * 
 * Spring Data JPA will automatically implement this interface.
 */
@Repository
public interface UnitTenantRepository extends JpaRepository<UnitTenant, Long> {
    // Add custom query methods here if needed in the future
	List<UnitTenant> findByUnitApartmentId(Long apartmentId);

	List<UnitTenant> findByUnitApartmentIdAndUnit_UnitNumberIn(Long apartmentId, List<Integer> unitNumbers);
	
	boolean existsByUnit_ApartmentIdAndRecStatusCodeNot(Long apartmentId, byte excludedStatus);
}
