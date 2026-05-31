package src.parkingLot;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class ParkingLot {

    private HashMap<VehicleType, List<ParkingSpot>> parkingSpots;
    
    public ParkingLot() {
        this.parkingSpots = new HashMap<>();
    }

    public void addParkingSpot(VehicleType vehicleType, ParkingSpot spot) {
        parkingSpots.computeIfAbsent(vehicleType, k -> new ArrayList<>()).add(spot);
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        List<ParkingSpot> spots = parkingSpots.get(vehicle.getType());
        if(spots == null || spots.isEmpty()) {
            throw new RuntimeException("No parking spots available for this vehicle type.");
        }
        for(ParkingSpot spot : spots) {
            if(!spot.isOccupied()) {
                spot.occupySpot();
                return new Ticket(UUID.randomUUID(), spot, vehicle, LocalDateTime.now());
            }
        }
        throw new RuntimeException("No available parking spot for this vehicle.");
    }

    public void unparkVehicle(Ticket ticket) {
        try {
            Thread.sleep(3000); // Simulate time taken to unpark
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        ticket.getParkingSpot().vacateSpot();
        ticket.setExitTime(LocalDateTime.now());
    }
}
