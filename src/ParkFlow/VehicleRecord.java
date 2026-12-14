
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
     public double calculateFee(LocalDateTime exitTime) {
         long minutes =Duration.between(EntryTime, exitTime).toMinutes();
         long hours = (minutes + 59) / 60;
         if (hours <= 0) {
             hours =1;
         }
         double baseRate = VehicleType.equals ("Motorcycle") ? 30.0 : 50.0;
         double hourlyRate = VehicleType.equals ("Motorcycle") ? 10.0 : 15.0;
         
         if (hours <=3) {
             return baseRate;
         }
         return baseRate + ((hours - 3) * hourlyRate);
     }
       
}
