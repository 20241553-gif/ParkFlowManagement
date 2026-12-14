
package ParkFlow;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VehicleRecord {
    private String PlateNumber;
    private String OwnerName;
    private String VehicleType;
    private LocalDateTime EntryTime;
    
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public VehicleRecord(String PlateNumber, String OwnerName, String VehicleType) {
        this.PlateNumber = PlateNumber.trim() .toUpperCase();
        this.OwnerName = OwnerName.trim();
        this.VehicleType = VehicleType;
        this.EntryTime = LocalDateTime.now();
    }
    
    public String getPlateNumber() { return PlateNumber; }
    public String getOwnerName() { return OwnerName; }
    public String getVehicleType() { return VehicleType; }
    public LocalDateTime getEntryTime() { return EntryTime; }
    
    public String getFormattedEntryTime() {
        return EntryTime.format(FORMATTER);
    }
    
   
           
    
    
}
