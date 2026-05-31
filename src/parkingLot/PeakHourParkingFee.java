package src.parkingLot;

import java.time.Duration;

public class PeakHourParkingFee implements ParkingFee {
    private final double PEAK_HOUR_MULTIPLIER = 1.5;

    @Override
    public double calculateFee(Ticket ticket) {
        Long secondsParked = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toSeconds();
        return BASE_FEE * secondsParked * PEAK_HOUR_MULTIPLIER;
    }

}
