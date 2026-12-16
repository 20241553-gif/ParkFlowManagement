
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
       
}
