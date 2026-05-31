package src.parkingLot;

public class ParkingSpot {
    private int id;
    private VehicleType type;
    private boolean isOccupied;

    public ParkingSpot(int id, VehicleType type) {
        this.id = id;
        this.type = type;
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }
    
    public void occupySpot() {
        isOccupied = true;
    }

    public void vacateSpot() {
        isOccupied = false;
    }
}
