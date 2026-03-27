package com.vending.admin.service.impl.machineimpl;



import com.vending.admin.dto.machinedto.MachineListDTO;
import com.vending.admin.repository.machinerepo.MachineListRepository;
import com.vending.admin.service.machineservice.MachineListService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Service
public class MachineListServiceImpl implements MachineListService {

    @Autowired
    private MachineListRepository repository;

    @Override
    public List<MachineListDTO> getMachineList() {

        List<Object[]> rows = repository.getMachineList();
        List<MachineListDTO> list = new ArrayList<>();

        for (Object[] r : rows) {

            list.add(new MachineListDTO(
                    ((Number) r[0]).longValue(),
                    (String) r[1],
                    (String) r[2],
                    (String) r[3],
                    (String) r[4],
                    r[5] != null ? ((Timestamp) r[5]).toLocalDateTime() : null
            ));
        }

        return list;
    }
}