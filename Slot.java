package com.smartparking;

public class Slot {
    private final int id;
    private final String slotNumber;
    private final String location;
    private final String status;

    public Slot(int id, String slotNumber, String location, String status) {
        this.id = id; this.slotNumber = slotNumber; this.location = location; this.status = status;
    }
    public int getId() { return id; }
    public String getSlotNumber() { return slotNumber; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
}
