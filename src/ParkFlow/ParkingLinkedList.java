
package ParkFlow;


public class ParkingLinkedList {
    
    private VehicleNode head;
    private int count;
    
    public ParkingLinkedList(){
      this.head = null;
      this.count = 0;
    
    }
    
    public int getCount() {
        return count;
    }
    
    public boolean addVehicle(VehicleRecord record) {
        if (searchByPlate(record.getPlateNumber()) != null) {
            return false;
        } 
        VehicleNode newNode = new VehicleNode(record);
        if (head == null){
            head = newNode;
        }else{  
            VehicleNode current = head;
            while (current.next != null){
                current = current.next;                
            }
            current.next = newNode;
        }
        count++;
        return true;
    }
    
    public VehicleRecord searchByPlate(String targetPlate) {
        String cleanTarget = targetPlate.trim() .toUpperCase();
        VehicleNode current = head;
        
        while (current != null) {
           if (current.data.getPlateNumber() .equals(cleanTarget)) {
                return current.data;
            }
            current = current.next;           
        }
        return null;
    }
    
    public VehicleRecord removeByPlate(String targetPlate) {
        String cleanTarget = targetPlate.trim() .toUpperCase();
        if (head == null){ 
            return null;
        }
        
        if (head.data.getPlateNumber().equals(cleanTarget)) {
            VehicleRecord removed = head.data;
            head = head.next;
            count--;
            return removed;
        }
        
        VehicleNode previous = head;
        VehicleNode current = head.next;
        
        while (current != null) {
            if (current.data.getPlateNumber() .equals(cleanTarget)) {
                VehicleRecord removed = current.data;
                previous.next = current.next;
                count--;
                return removed;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }
    
    public VehicleRecord[] getAllRecords() {
        VehicleRecord[] records = new VehicleRecord[count];
        VehicleNode current = head;
        int index = 0;
        
        while (current != null && index < count){
            records[index] = current.data;
            current = current.next;
            index++;
        }
        return records;
    }    
        
}
