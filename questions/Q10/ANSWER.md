# Q10 – Integration, testing and adaptation

The integrated prototype registers patients/doctors, allocates appointments/tokens, orders the waiting queue, generates bills and prints a summary. Teleconsultation applies a 20% fee reduction; eligible patients receive a configurable 25% subsidy through FeePolicy. This is an extension, not a redesign: Appointment.Mode and FeePolicy isolate the new requirements. The report includes 12 test cases, expected outcomes, impact analysis, limitations and future work. Run the README commands to verify locally; add genuine screenshots yourself.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
