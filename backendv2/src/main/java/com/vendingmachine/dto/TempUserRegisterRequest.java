package com.vendingmachine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public class TempUserRegisterRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Machine serial is required")
    private String machineSerial;

    public TempUserRegisterRequest() {
    }

    public TempUserRegisterRequest(String name, String email, String machineSerial) {
        this.name = name;
        this.email = email;
        this.machineSerial = machineSerial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMachineSerial() {
        return machineSerial;
    }

    public void setMachineSerial(String machineSerial) {
        this.machineSerial = machineSerial;
    }
}
