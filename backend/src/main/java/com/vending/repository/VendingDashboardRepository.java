package com.vending.repository;

import com.vending.dto.VendingDashboardItemDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class VendingDashboardRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public VendingDashboardRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    
    public List<VendingDashboardItemDto> getVendingDashboardItems(Integer machineId) {
        String sql = """
            SELECT 
                i.item_id,
                i.item_name,
                i.item_description,
                i.item_image_url,
                i.item_category,
                COALESCE(s.vms_quantity, 0) as quantity,
                COALESCE(rc.rcm_item_price, 0.00) as price
            FROM tb_vm_row_item vmi
            JOIN tb_items_mtr i ON vmi.vmi_item_id = i.item_id
            LEFT JOIN tb_vm_row_stock s ON vmi.vmi_id = s.vms_vmi_id
            LEFT JOIN tb_vm_location_mapping vlm ON vmi.vmi_vm_mch_id = vlm.vm_loc_vm_mch_id
            LEFT JOIN tb_rate_card_mtr rc ON i.item_id = rcm_item_id 
                AND vlm.vm_loc_vm_location_id = rcm_vm_location_id
                AND rcm_status = 1
                AND CURRENT_DATE BETWEEN rcm_effective_date_from AND COALESCE(rcm_effective_date_to, '9999-12-31')
            WHERE vmi.vmi_vm_mch_id = ? 
                AND vmi.vmi_status = 1
                AND i.item_status = 1
            ORDER BY vmi.vmi_row_id
            """;
        
        return jdbcTemplate.query(sql, new Object[]{machineId}, (rs, rowNum) -> {
            VendingDashboardItemDto dto = new VendingDashboardItemDto();
            dto.setItemId(rs.getInt("item_id"));
            dto.setItemName(rs.getString("item_name"));
            dto.setItemDescription(rs.getString("item_description"));
            dto.setItemImageUrl(rs.getString("item_image_url"));
            dto.setItemCategory(rs.getInt("item_category"));
            dto.setQuantity(rs.getInt("quantity"));
            dto.setPrice(rs.getBigDecimal("price"));
            return dto;
        });
    }
}
