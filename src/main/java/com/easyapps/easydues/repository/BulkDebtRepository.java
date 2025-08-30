package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.BulkDebt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BulkDebtRepository extends JpaRepository<BulkDebt, Long>, JpaSpecificationExecutor<BulkDebt> {

    // Belirli bir apartmana ait tüm toplu borç kayıtlarını getir
    List<BulkDebt> findByApartmentId(Long apartmentId);

    // Belirli bir ücret türüne ait toplu borç kayıtlarını getir
    List<BulkDebt> findByFeeTypeId(Long feeTypeId);

    // Belirli bir yıl ve ay için toplu borç kayıtlarını getir
    List<BulkDebt> findByYearAndMonth(Integer year, Integer month);
    
    List<BulkDebt> findByManagerId(Long managerId);
    
    @Query("""
    	    SELECT b FROM BulkDebt b
    	    JOIN FETCH b.apartment
    	    JOIN FETCH b.feeType
    	    WHERE b.manager.id = :managerId
    	""")
    	List<BulkDebt> findByManagerWithRelations(@Param("managerId") Long managerId);
}

