package model;
public class EmergencyPatient extends Patient {
    private final String emergencyNote;
    public EmergencyPatient(String id, String name, int age, String note) {
        super(id, name, age, false);
        if (note == null || note.isBlank()) throw new IllegalArgumentException("Emergency note is required");
        this.emergencyNote = note;
    }
    public String getEmergencyNote() { return emergencyNote; }
    @Override public String getCategory() { return "EMERGENCY"; }
    @Override public int calculatePriority() { return 100; }
}