package com.vendingmachine.service;

import com.vendingmachine.dto.TempUserRegisterRequest;
import com.vendingmachine.dto.TempUserRegisterResponse;
import com.vendingmachine.dto.TempUserValidateResponse;
import com.vendingmachine.entity.TempUser;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.repository.TempUserRepository;
import com.vendingmachine.repository.VendingMachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TempUserService {

    @Autowired
    private TempUserRepository tempUserRepository;

    @Autowired
    private VendingMachineRepository vendingMachineRepository;

    public TempUserRegisterResponse registerTempUser(TempUserRegisterRequest request) {
        String sessionId = generateSessionId();
        
        Optional<VendingMachine> machineOpt = vendingMachineRepository.findByMchSerialNumber(request.getMachineSerial());
        if (machineOpt.isEmpty()) {
            throw new RuntimeException("Machine not found with serial: " + request.getMachineSerial());
        }
        
        VendingMachine machine = machineOpt.get();
        
        TempUser tempUser = new TempUser();
        tempUser.setTempSessionId(sessionId);
        tempUser.setTempName(request.getName());
        tempUser.setTempEmail(request.getEmail());
        tempUser.setTempMobile(null);
        tempUser.setTempDeviceId(null);
        
        tempUserRepository.save(tempUser);
        
        String redirectUrl = "/machines/" + machine.getMchId() + "/products";
        
        return new TempUserRegisterResponse(sessionId, "TEMP", machine.getMchId(), redirectUrl);
    }

    public TempUserValidateResponse validateSession(String sessionId) {
        Optional<TempUser> tempUserOpt = tempUserRepository.findByTempSessionId(sessionId);
        
        if (tempUserOpt.isPresent()) {
            TempUser tempUser = tempUserOpt.get();
            return new TempUserValidateResponse(true, tempUser.getTempName(), tempUser.getTempSessionId());
        } else {
            return new TempUserValidateResponse(false, null, null);
        }
    }

    private String generateSessionId() {
        return "sess_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
