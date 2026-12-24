# Q9 – Encapsulation, packages and validation

The solution is divided into model, service and app packages. Domain fields are private; required public operations are exposed through methods. Constructors reject blank IDs/names, invalid ages, negative fees, invalid discounts and invalid bill amounts. Service methods reject duplicate IDs, missing entities, unavailable slots and booking conflicts. Controlled updates protect invariants. See Q9 and the source packages.

**Full explanation:** [docs/ASSIGNMENT-REPORT.md](../../docs/ASSIGNMENT-REPORT.md)

**Related implementation:** [src/](../../src/)
