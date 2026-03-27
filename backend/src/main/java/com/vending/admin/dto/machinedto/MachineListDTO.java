package com.vending.admin.dto.machinedto;



import java.time.LocalDateTime;

public class MachineListDTO {

    private Long machineId;
    private String machineCode;   // VM001
    private String name;          // Main Lobby Machine
    private String location;
    private String status;
    private LocalDateTime lastSeen;

    public MachineListDTO(Long machineId, String machineCode, String name,
                          String location, String status, LocalDateTime lastSeen) {
        this.machineId = machineId;
        this.machineCode = machineCode;
        this.name = name;
        this.location = location;
        this.status = status;
        this.lastSeen = lastSeen;
    }

    public Long getMachineId() { return machineId; }
    public String getMachineCode() { return machineCode; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public LocalDateTime getLastSeen() { return lastSeen; }
}