# Q6 – Inheritance hierarchy

Patient (abstract) is the parent of WalkInPatient, AppointmentPatient and EmergencyPatient. Shared identity, age, subsidy eligibility and notification behaviour are inherited; category and priority are specialised. Java invokes the parent constructor before subclass initialization through super(...). Inheritance fits stable patient categories; composition/strategy is better if priority combinations become highly configurable. UML is included in Q6 of the consolidated report.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
