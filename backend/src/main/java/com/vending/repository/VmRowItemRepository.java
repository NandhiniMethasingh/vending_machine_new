package com.vending.repository;

import com.vending.entity.Order;
import com.vending.entity.VmRowItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VmRowItemRepository extends JpaRepository<VmRowItem, Integer> {
    
    List<VmRowItem> findByVmiVmMchIdAndVmiStatus(Integer vmMchId, Integer status);
    
    @Query("SELECT vmi FROM VmRowItem vmi WHERE vmi.vmiVmMchId = :vmMchId AND vmi.vmiStatus = 1")
    List<VmRowItem> findActiveItemsByMachineId(@Param("vmMchId") Integer vmMchId);

    Optional<VmRowItem> findByVmiVmMchIdAndVmiRowId(
            Integer vmMchId,
            Integer rowId
    );
}