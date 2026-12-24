package model;
public interface QueueEligible {
    int calculatePriority();
    default boolean isPriorityCase() { return calculatePriority() > 0; }
}