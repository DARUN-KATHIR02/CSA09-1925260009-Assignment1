# Q4 – Classes, objects and constructors

Patient is abstract; Doctor stores identity, specialisation, fee and available slots; Appointment associates one patient and doctor with date/time/mode/token; Bill stores gross, discount, payable and paid state. Constructors validate required values. WalkInPatient has overloaded constructors; subclasses invoke super(...), while this can delegate between constructors or distinguish fields. Private fields and immutable values prevent invalid object states. See Q4 and src/model/.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
