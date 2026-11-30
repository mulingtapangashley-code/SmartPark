package smartpark;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

final class ParkingLot {
    static final int CAPACITY = VehicleType.CAR.capacity() + VehicleType.MOTORCYCLE.capacity();
    private final Visit[] slots = new Visit[CAPACITY];

    enum VehicleType {
        CAR("Car", "30.00", 40, "C"),
        MOTORCYCLE("Motorcycle", "20.00", 62, "M");

        private final String label;
        private final BigDecimal fee;
        private final int capacity;
        private final String slotPrefix;

        VehicleType(String label, String fee, int capacity, String slotPrefix) {
            this.label = label;
            this.fee = new BigDecimal(fee);
            this.capacity = capacity;
            this.slotPrefix = slotPrefix;
        }

        BigDecimal fee() {
            return fee;
        }

        int capacity() {
            return capacity;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    record Visit(String owner, String plate, VehicleType type, int slot, Instant timeIn) {
        String slotLabel() {
            return String.format(Locale.ROOT, "%s%02d", type.slotPrefix, slot);
        }
    }

    record Receipt(Visit visit, Instant timeOut, BigDecimal received, BigDecimal change) {}

    List<Visit> parkedVehicles() {
        return Arrays.stream(slots).filter(Objects::nonNull).toList();
    }

    int available() {
        return available(VehicleType.CAR) + available(VehicleType.MOTORCYCLE);
    }

    int available(VehicleType type) {
        int start = firstIndex(type);
        int end = start + type.capacity();
        int count = 0;
        for (int i = start; i < end; i++) {
            if (slots[i] == null) {
                count++;
            }
        }
        return count;
    }

    Visit find(String plate) {
        String key = plateKey(plate);
        for (Visit visit : slots) {
            if (visit != null && plateKey(visit.plate()).equals(key)) {
                return visit;
            }
        }
        return null;
    }

    Visit park(String owner, String plate, VehicleType type) {
        if (owner.isBlank() || plateKey(plate).isEmpty() || type == null) {
            throw new IllegalArgumentException("Enter the owner and plate number, and select a vehicle type.");
        }
        if (find(plate) != null) {
            throw new IllegalArgumentException("That plate is already parked.");
        }
        int start = firstIndex(type);
        int end = start + type.capacity();
        for (int i = start; i < end; i++) {
            if (slots[i] == null) {
                Visit visit = new Visit(owner.strip(), plate.strip().toUpperCase(Locale.ROOT),
                        type, i - start + 1, Instant.now());
                slots[i] = visit;
                return visit;
            }
        }
        throw new IllegalArgumentException(type + " parking is full.");
    }

    Receipt checkout(Visit visit, BigDecimal received) {
        int index = firstIndex(visit.type()) + visit.slot() - 1;
        if (slots[index] != visit) {
            throw new IllegalArgumentException("This vehicle is no longer parked.");
        }
        BigDecimal change = received.subtract(visit.type().fee());
        if (change.signum() < 0) {
            throw new IllegalArgumentException("Cash received must cover the parking fee.");
        }
        Instant timeOut = Instant.now();
        if (timeOut.isBefore(visit.timeIn())) {
            timeOut = visit.timeIn();
        }
        Receipt receipt = new Receipt(visit, timeOut, received, change);
        slots[index] = null;
        return receipt;
    }

    private static int firstIndex(VehicleType type) {
        return type == VehicleType.CAR ? 0 : VehicleType.CAR.capacity();
    }

    private static String plateKey(String plate) {
        return plate.replaceAll("(?U)\\s+", "").toUpperCase(Locale.ROOT);
    }
}
