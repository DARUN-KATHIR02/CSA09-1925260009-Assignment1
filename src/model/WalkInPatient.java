package model;
public class WalkInPatient extends Patient {
    public WalkInPatient(String id, String name, int age) { this(id, name, age, false); }
    public WalkInPatient(String id, String name, int age, boolean subsidyEligible) {
        super(id, name, age, subsidyEligible);
    }
    @Override public String getCategory() { return "WALK_IN"; }
    @Override public int calculatePriority() { return getAge() >= 60 ? 2 : 1; }
}