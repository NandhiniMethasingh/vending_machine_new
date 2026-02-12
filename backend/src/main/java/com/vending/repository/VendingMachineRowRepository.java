package com.vending.repository;

import com.vending.entity.VendingMachineRow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendingMachineRowRepository extends JpaRepository<VendingMachineRow, Integer> {
    
    Optional<VendingMachineRow> findByVmRowVmMchIdAndVmRowId(Integer vmMchId, Integer rowId);
    
    List<VendingMachineRow> findByVmRowVmMchId(Integer vmMchId);
    
    @Query("SELECT vmr FROM VendingMachineRow vmr WHERE vmr.vmRowVmMchId = :vmMchId AND vmr.vmRowId = :rowId")
    Optional<VendingMachineRow> findByMachineAndRow(@Param("vmMchId") Integer vmMchId, @Param("rowId") Integer rowId);
}
