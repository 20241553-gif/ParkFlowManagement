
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
        return records; }    
    
    public VehicleRecord[] getSortedRecords(String sortBy){
        VehicleRecord[] records = getAllRecords();
        int n = records.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++){
                boolean shouldSwap = false;
                
                if (sortBy.equals("Plate Number (A-Z)")){
                    if (records[j].getPlateNumber().compareTo(records[minIndex].getPlateNumber()) < 0) {
                        shouldSwap = true;
                }
            } else if (sortBy.equals("Owner Name (A-Z)")){
                if (records[j].getOwnerName().compareToIgnoreCase(records[minIndex].getOwnerName()) < 0) {
                        shouldSwap = true;
            }
        }else if (sortBy.equals("Newest First")) {
                    if (records[j].getEntryTime().isAfter(records[minIndex].getEntryTime())) {
                        shouldSwap = true;
                }
            }
            
                if (shouldSwap) {
                    minIndex = j;   
                }
                
                VehicleRecord temp = records[minIndex];
            records[minIndex] = records[i];
            records[i] = temp;
        }
    } 
        return records;
    }
}
