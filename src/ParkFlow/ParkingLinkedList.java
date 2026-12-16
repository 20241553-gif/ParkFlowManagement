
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
       
}
