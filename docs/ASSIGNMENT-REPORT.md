# Assignment 1 – CO1: Object-Oriented System Design and Implementation
## Community Health-Centre Appointment and Queue Management System

**Student:** Darun Kathir  
**Register number:** 1925260009  
**Course:** CSA09 – Programming in Java  
**Total:** 50 marks

> Evidence note: execution screenshot/evidence space is intentionally reserved for the student. The test table distinguishes expected behaviour from the code-level walkthrough; run the program locally and capture genuine output before submission.

## System scope and assumptions
The centre handles walk-in, scheduled and emergency patients. Doctors publish dated time slots and have a speciality and consultation fee. Appointment slots are exclusive per doctor. Emergency patients have the highest queue priority, followed by booked appointment patients, then walk-ins; senior citizens receive an increased priority within their category. A token is unique during one application run. Data is held in memory, so restarting the application resets records and token sequence. A production system would persist data and coordinate token allocation across branches.

## Q1 – Analyse the Problem and Identify Objects (4 marks)
**Inputs:** patient ID/name/age/category, subsidy eligibility, emergency note or appointment reference; doctor ID/name/specialisation/fee; date/time/mode; payment action.

**Outputs:** registration confirmation, token, appointment result, queue call order, bill (gross, discount, payable), and daily counts.

| Candidate class | Entity / attributes | Responsibilities / operations |
|---|---|---|
| Patient (abstract) | patientId, name, age, subsidyEligible | common identity, validation, category contract |
| WalkInPatient | inherited patient data | walk-in queue priority |
| AppointmentPatient | appointmentReference | scheduled-patient priority |
| EmergencyPatient | emergencyNote | highest priority |
| Doctor | doctorId, name, specialisation, consultationFee, available slots | publish and reserve slots |
| Appointment | patient, doctor, date, time, mode, token | immutable booking record |
| Bill | patient, gross, discount, amountDue, paid | represent charge and payment state |
| HealthCentreService | patient/doctor registries, bookings, queue, sequences | coordinate use cases |
| FeePolicy | policy behaviour | calculate standard/subsidised charge |

Entities are the objects with identity and lifecycle; attributes describe them, while methods implement operations. The service is an application coordinator rather than a real-world person/entity.

**Business rules and assumptions**
1. Patient IDs and doctor IDs are nonblank and unique in the centre registry.
2. Token numbers are positive and sequential within one running centre instance.
3. A doctor cannot have two appointments at the same date/time; different doctors may use the same time.
4. A booking must use a published, unreserved slot and a date that is not in the past.
5. Emergency queue priority is highest; ties are deterministic by patient ID.
6. Appointment category outranks ordinary walk-in; age 60+ increases the category priority.
7. Emergency patients are queued for immediate assessment; an emergency should not be delayed merely to preserve a normal appointment schedule.
8. Billing uses decimal arithmetic and cannot produce a negative payable amount.

## Q2 – Select Data Types and Represent the Data (4 marks)
| Data | Java type | Reason |
|---|---|---|
| Patient/doctor ID | String | identifiers may contain letters and leading zeroes |
| Age | int | whole years with bounded validation |
| Appointment date | LocalDate | date-only value |
| Appointment time | LocalTime | time-of-day value |
| Token number | int | positive sequence for this prototype |
| Consultation fee | BigDecimal | exact decimal currency arithmetic |
| Payment status | boolean (or enum in an extended system) | paid/unpaid state |

**Array representation:** a jagged structure can represent variable slot counts per doctor:
`String[] doctorIds = {"D01", "D02"};`
`String[][] slots = {{"09:00","09:30"}, {"10:00"}};`
`String[][] waitingIds = {{"P01","P03"}, {"P02"}};`
Row index maps to the corresponding doctor; each row may have a different number of slots/waiting patients. The implementation uses collections for dynamic insertion/removal, while the above arrays satisfy the requested design representation.

**Validation and conversion:** parse age with `Integer.parseInt` inside a guarded input routine; reject non-numeric and out-of-range values. Parse dates/times with `LocalDate.parse` and `LocalTime.parse`, handling `DateTimeParseException`. Validate IDs and fees before object creation. Do not convert currency to `double`: binary floating-point can introduce rounding error. An integer token counter can overflow after its maximum value; production systems should use a database sequence or long/distributed identifier.

**Sample:** doctor D01 → slots [10:00, 10:30]; D02 → [09:00]; queue → [P001, P002] for doctor row D01 and [P003] for D02.

## Q3 – Develop the Decision and Iteration Logic (4 marks)
### (a) Allocate next available appointment slot
```text
ALGORITHM AllocateSlot(doctor, requestedDate, requestedTime)
    IF doctor is NULL OR requestedDate is NULL OR requestedTime is NULL
        RETURN INVALID_INPUT
    END IF
    IF requestedDate is before TODAY
        RETURN INVALID_DATE
    END IF
    FOR each slot IN doctor.availableSlots(requestedDate)
        IF slot equals requestedTime AND slot is not reserved
            reserve slot
            RETURN slot
        END IF
    END FOR
    RETURN NO_SLOT_AVAILABLE
END ALGORITHM
```
### (b) Select next waiting patient
```text
ALGORITHM SelectNextPatient(queue)
    IF queue is empty
        RETURN NO_PATIENT
    END IF
    selected <- patient with greatest calculatePriority()
    IF two patients have equal priority
        choose earlier queue arrival (or stable patient-ID tie-break)
    END IF
    remove selected from queue
    RETURN selected
END ALGORITHM
```
The Java priority queue uses descending priority and patient ID as a deterministic tie-break. A loop terminates when all candidate slots have been examined or the queue becomes empty. `if/else` handles mutually exclusive rules; `switch` is suitable for category/mode choices; `break` exits a loop or switch; `continue` skips an invalid candidate; `return` exits a method with its result. If no slot exists, the caller receives a clear exception/result and must offer another slot rather than silently double-book.

## Q4 – Design Classes, Objects and Constructors (4 marks)
The model package defines Patient, Doctor, Appointment and Bill. Patient is abstract and owns common patient state. WalkInPatient, AppointmentPatient and EmergencyPatient specialise it. Appointment holds references to one Patient and one Doctor (association). Bill refers to the Patient. HealthCentreService coordinates registries and bookings.

Constructor overloading is shown in WalkInPatient (with and without subsidy flag) and Patient subclasses. The `this` keyword distinguishes fields from parameters and can delegate to another constructor; `super(...)` invokes the parent constructor and validates common fields before subclass initialization. For example:
```java
Patient p = new WalkInPatient("P100", "Ravi", 30);
Doctor d = new Doctor("D10", "Dr. Rao", "General Medicine",
                      new BigDecimal("450.00"));
```
Invalid state is prevented by private final fields, constructor checks, non-null requirements, nonnegative fee checks and controlled state changes. Appointment and Bill are immutable except Bill's controlled paid flag.

## Q5 – Apply Static Members and Object Life Cycle (4 marks)
A token sequence and registered-patient count may be class-wide **only if there is exactly one centre instance**. A static `nextToken` is shared by all objects in one JVM, but two branches in the same process would unintentionally share a sequence; separate processes would each restart it and could issue duplicates. Therefore this prototype keeps sequence/count in HealthCentreService instance state. A multi-branch deployment should scope sequence by branch and persist allocation transactionally in a database.

Object lifecycle: objects are created with `new`; references in maps, appointments and queues keep them reachable. When no reachable reference remains, an object becomes eligible for garbage collection. Garbage collection timing is not deterministic and should not be used for business cleanup. Static references can keep objects reachable for the lifetime of the class loader.

## Q6 – Build an Inheritance Hierarchy (4 marks)
```text
                 <<interface>> QueueEligible
                          ^
                          |
                 Patient (abstract)
                /        |          \
       WalkInPatient  AppointmentPatient  EmergencyPatient
```
All subclasses inherit patient identity, age, subsidy eligibility and notification behaviour. They specialise category and `calculatePriority()`; AppointmentPatient also stores an appointment reference, while EmergencyPatient stores an emergency note. Each subclass constructor calls `super` first; Java initializes the parent portion before subclass fields.

Inheritance is appropriate for stable shared identity/behaviour and the three explicit patient types. Priority can change independently of patient category in a future system, so a pluggable priority strategy/composition would be preferable if categories become configurable. This avoids creating many subclasses for combinations such as senior + subsidised + emergency.

## Q7 – Override Behaviour and Use Polymorphism (4 marks)
Each patient subtype overrides `calculatePriority()`. A parent-type collection can hold all concrete types:
```java
Patient[] queue = {
    new WalkInPatient("P1", "Asha", 35),
    new AppointmentPatient("P2", "Bala", 40, "R-2"),
    new EmergencyPatient("P3", "Charan", 50, "urgent")
};
for (Patient p : queue) System.out.println(p.calculatePriority());
```
At runtime, a call through a `Patient` reference dispatches to the actual object's override (dynamic dispatch). For example, the reference to EmergencyPatient calls EmergencyPatient.calculatePriority(), returning 100, not a parent implementation. Compile-time overloading is demonstrated by WalkInPatient constructors with different parameter lists.

`@Override` lets the compiler verify a genuine override. `final` can prevent a method from being overridden or a class from being extended where invariants require it. `equals()` defines logical equality (here patient ID); `hashCode()` must be consistent with equals so hash-based collections behave correctly.

## Q8 – Introduce Abstraction and Interfaces (4 marks)
Patient is abstract because a generic patient has shared state but category-specific priority/category behaviour. QueueEligible defines the queue-priority contract. Notifiable defines a notification contract and demonstrates multiple-interface implementation because Patient implements both. Notifiable also provides a static formatting helper; QueueEligible provides a default `isPriorityCase()` method. Interfaces separate capability from class inheritance and allow another class hierarchy to participate without extending Patient.

## Q9 – Apply Encapsulation, Packages and Validation (6 marks)
**Packages:** `model` contains domain entities and interfaces; `service` contains business coordination and fee policies; `app` contains the entry point. Public classes expose the required API; fields are private; constructors and methods are public where callers need them; subclass constructors use protected access for the abstract Patient base constructor. Internal registries and counters are private.

**Validation implemented:** blank patient/doctor IDs and names are rejected; ages outside 0–125 are rejected; negative doctor fees are rejected; invalid discount rates and bill amounts are rejected; duplicate patient/doctor IDs are rejected; missing patients/doctors and unavailable/conflicting appointments are rejected. A slot is reserved only after availability/conflict checks. Patient state is immutable after construction, while Bill payment changes through `markPaid()`.

Encapsulation protects invariants by preventing arbitrary field writes. All updates pass through methods that can validate inputs, so an invalid age, fee or appointment conflict cannot be introduced through direct public-field access.

## Q10 – Integrate, Test and Adapt the System (12 marks)
### Integrated features
The runnable prototype registers patients and doctors, publishes slots, books appointments, assigns tokens, enqueues/calls patients by priority, generates bills and prints a daily summary. Teleconsultation is represented by Appointment.Mode.TELECONSULTATION and a fee policy applies a 20% mode reduction. SubsidisedFeePolicy applies a further configurable 25% discount to eligible patients. FeePolicy isolates pricing rules so new policies do not require rewriting appointment or patient classes.

### Test plan
| ID | Scenario | Expected result | Code-level result / verification |
|---|---|---|---|
| T01 | Register valid patient | Patient stored | registerPatient stores unique ID |
| T02 | Register duplicate ID | Reject duplicate | putIfAbsent check throws exception |
| T03 | Age below zero | Reject invalid age | Patient constructor throws exception |
| T04 | Valid published slot | Appointment and positive token | bookAppointment reserves slot and creates booking |
| T05 | Book same doctor/date/time twice | Reject conflict | conflict scan / reserved slot check rejects |
| T06 | Request unpublished slot | Reject unavailable slot | reserveSlot returns false |
| T07 | Queue emergency, appointment, walk-in | Emergency called first | comparator sorts descending priority |
| T08 | Empty queue | No patient returned | poll returns null |
| T09 | Eligible teleconsultation patient, base Rs.500 | Rs.300 payable at 20% mode reduction then 25% subsidy | policy arithmetic: 500 × .80 × .75 = 300 |
| T10 | Negative doctor fee | Reject doctor | Doctor constructor validates fee |
| T11 | Negative or >100% subsidy rate | Reject policy | SubsidisedFeePolicy validates rate |
| T12 | Valid daily summary | Correct counts | service exposes current in-memory counts |

**Execution status:** the rows above are a source-level walkthrough of the implemented branches, not a claim that an external runtime test was executed here. Compile and run with the README commands, compare the console output with these expected results, and add your own actual execution notes/screenshots.

### Change impact analysis
| Requirement | Affected component | Design impact |
|---|---|---|
| Teleconsultation | Appointment.Mode, FeePolicy | add mode enum value and policy branch; booking model remains stable |
| Subsidised fee | Patient.subsidyEligible, SubsidisedFeePolicy | add eligibility data and independent pricing strategy |
| New patient category | Patient subclass / QueueEligible | add subtype without changing service queue algorithm |
| New fee rule | FeePolicy implementation | add policy class and inject it into bill generation |

**Decision: extend, do not redesign.** The existing abstraction points (Patient, QueueEligible, FeePolicy, Appointment.Mode) isolate likely changes. Teleconsultation is a booking mode, not a separate patient identity; subsidy is an eligibility attribute/policy, not a new patient subclass. This avoids class explosion and limits regression risk.

### Limitations and future improvements
- In-memory data is lost on restart; add a relational database and transactional persistence.
- Token allocation is local to one service instance; use branch-scoped database sequences for concurrent branches.
- Authentication, role-based access, audit trails, privacy controls and secure handling of patient data are not implemented.
- Appointment duration, doctor leave, cancellation, rescheduling and time-zone handling need richer scheduling rules.
- Queue priority policy needs clinical governance and fairness safeguards to prevent indefinite waiting.
- Payment integration and receipt numbering are outside this prototype.
- Add automated JUnit tests, input menus, logging and deployment configuration.

## Conclusion
The design uses encapsulation, inheritance, overriding, polymorphism, abstract classes, interfaces, packages and validation to model the centre. Composition connects patients, doctors, appointments and bills while fee and queue policies remain extensible. The new teleconsultation and subsidy requirements are accommodated through existing extension points without destabilising the core model. The prototype is suitable for demonstrating CO1 concepts; persistence, security, concurrency and full clinical scheduling remain future work.

## References
1. SIMATS, School of Computing, *CSA09 Programming in Java – Assignment 1, CO1: Object-Oriented System Design and Implementation*, supplied assignment brief, pp. 1–5.
2. Oracle, *Java SE Documentation*, https://docs.oracle.com/en/java/
3. Oracle, *Java Language Specification*, https://docs.oracle.com/javase/specs/
