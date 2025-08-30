package com.easyapps.easydues.repository;

import com.easyapps.easydues.model.FeeType;
import com.easyapps.easydues.model.UnitOwnerDebt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnitOwnerDebtRepository extends JpaRepository<UnitOwnerDebt, Long> {
    List<UnitOwnerDebt> findByUnitOwnerId(Long unitOwnerId);
    boolean existsByFeeType(FeeType feeType);
}
