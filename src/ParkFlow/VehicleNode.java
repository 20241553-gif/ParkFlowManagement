
package ParkFlow;


public class VehicleNode {
    public VehicleRecord data;
    public VehicleNode next;
    
    public VehicleNode(VehicleRecord data) {
        this.data = data;
        this.next = null;
    }
 
}
