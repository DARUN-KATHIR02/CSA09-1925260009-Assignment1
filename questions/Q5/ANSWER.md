# Q5 – Static members and object life cycle

A static token counter is suitable only for one centre-wide sequence in a single JVM. Multiple branches need branch-scoped persistent sequences to avoid collisions or unwanted sharing. This implementation keeps counters in HealthCentreService instance state. Objects are created with new, remain reachable through references in maps/lists/queues, and become eligible for garbage collection only when unreachable. Collection timing is nondeterministic. See Q5.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
