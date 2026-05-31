package src.parkingLot;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID id;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket(UUID id, ParkingSpot parkingSpot, Vehicle vehicle, LocalDateTime entryTime) {
        this.id = id;
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
    public LocalDateTime getExitTime() {
        return exitTime;
    }
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
}
