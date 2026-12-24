# Q3 – Decision and iteration logic

Slot allocation validates inputs/date, scans the requested doctor's available slots, reserves the first exact unreserved match and returns NO_SLOT_AVAILABLE when none exists. Queue selection returns NO_PATIENT for an empty queue; otherwise it removes the highest-priority patient and uses a stable tie-break. if/else handles conditions, switch handles enumerated modes/categories, break exits loops/switches, continue skips candidates, and return exits a method. Full SIMATS-style pseudocode is in docs/ASSIGNMENT-REPORT.md, Q3.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
