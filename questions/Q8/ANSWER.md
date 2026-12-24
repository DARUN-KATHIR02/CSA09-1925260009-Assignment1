# Q8 – Abstraction and interfaces

Patient is abstract because common identity/state is shared while category and priority are subtype-specific. QueueEligible defines the priority contract; Notifiable defines notification behaviour. Patient implements both interfaces, demonstrating multiple interface implementation. QueueEligible includes a default helper and Notifiable includes a static formatter. See src/model/ and Q8.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
