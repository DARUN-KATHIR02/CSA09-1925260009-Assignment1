# Q1 – Problem analysis

Inputs include patient details, category, doctor details, slots, appointment mode and payment status. Outputs are registrations, tokens, bookings, queue order, bills and daily totals. Core entities are Patient, Doctor, Appointment and Bill; Patient is abstract with WalkInPatient, AppointmentPatient and EmergencyPatient specialisations. HealthCentreService coordinates use cases. Attributes describe entities; methods perform operations. IDs are unique and nonblank; tokens are unique per running instance; a doctor cannot be double-booked in one slot; emergency cases receive highest priority. See the complete class-responsibility table and assumptions in docs/ASSIGNMENT-REPORT.md, Q1.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
