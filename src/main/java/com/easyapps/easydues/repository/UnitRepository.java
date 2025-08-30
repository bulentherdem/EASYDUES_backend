package com.easyapps.easydues.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import com.easyapps.easydues.model.Unit;
import com.easyapps.easydues.model.Apartment;
import java.util.List;

public interface UnitRepository extends JpaRepository<Unit, Long> {
    @EntityGraph(value = "Unit.withOwnersAndTenants")

	List<Unit> findByApartment(Apartment apartment, Sort ascending);

    // ApartmentId'ye göre Unit listesini unitNumber'a göre sırala
    List<Unit> findByApartmentIdOrderByUnitNumberAsc(Long apartmentId);
    
}
