package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.FeeType;
import com.easyapps.easydues.model.UnitTenantDebt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitTenantDebtRepository extends JpaRepository<UnitTenantDebt, Long> {
    List<UnitTenantDebt> findByUnitTenantId(Long unitTenantId);
    boolean existsByFeeType(FeeType feeType);
}
