# Salary Tax Calculator

A collaborative Java project that explores modular salary calculation, unit testing and continuous integration using Maven and Jenkins. Four student developers worked on separate calculation modules and shared build infrastructure through Git feature branches.

> **Project status:** educational prototype under integration. The default branch contains the tax-deduction module; the salary input, allowance and net-salary implementations are retained in their original branches. The fixed calculation rate is a classroom assumption, not an official tax rate or payroll recommendation.

## Technology stack

| Technology | Purpose |
| --- | --- |
| Java | Calculation logic |
| Maven | Build and dependency management |
| JUnit | Module-level automated tests |
| Jenkins | CI pipeline configuration |
| Git / GitHub | Version control, parallel development and pull requests |

## Module architecture

The intended integration flow is shown below; it is not yet a single runnable application on the default branch.

```mermaid
flowchart LR
    A[Basic salary input] --> B[Allowance calculation]
    B --> C[Tax deduction]
    C --> D[Net salary calculation]
```

| Module | Original branch | Status |
| --- | --- | --- |
| Basic salary input | [basicsalary](https://github.com/Avantika580/salary-tax-calculator/tree/basicsalary) | Open [PR #1](https://github.com/Avantika580/salary-tax-calculator/pull/1) |
| Allowance calculation | [allowance-module](https://github.com/Avantika580/salary-tax-calculator/tree/allowance-module) | Separate implementation and tests |
| Tax deduction | [tax_deduction](https://github.com/Avantika580/salary-tax-calculator/tree/tax_deduction) | Calculation and tests present on main; original branch retained |
| Net salary | [member4-net-salary](https://github.com/Avantika580/salary-tax-calculator/tree/member4-net-salary) | Separate implementation and tests |

## Team contributions

The following credits are based on the visible Git history across the original branches, not inferred from GitHub's default-branch contributor count.

| Contributor | Recorded work |
| --- | --- |
| [Avantika Gurav](https://github.com/Avantika580) (also [avantikagurav-coder](https://github.com/avantikagurav-coder)) | Tax deduction logic, JUnit tests, Maven configuration and Jenkins pipeline |
| [esha801](https://github.com/esha801) | Basic salary input; submitted PR #1 |
| [ManishaPatil21](https://github.com/ManishaPatil21) | Allowance calculator, Maven configuration and JUnit tests |
| [manushrideshpande](https://github.com/manushrideshpande) | Basic salary updates and project structure / Jenkins pipeline changes, including on the net-salary branch |

See the [branch history](https://github.com/Avantika580/salary-tax-calculator/branches), [main commit history](https://github.com/Avantika580/salary-tax-calculator/commits/main/) and [pull requests](https://github.com/Avantika580/salary-tax-calculator/pulls) for original attribution.

## Current source layout

```text
salary-tax-calculator/
├── Jenkinsfile
├── pom.xml
├── README.md
└── src/
    ├── main/taxdeduction.java
    └── taxdeductiontest.java
```

## Build and testing

Prerequisites for the intended build: a JDK (17 or newer) and Maven 3.8+.

```bash
git clone https://github.com/Avantika580/salary-tax-calculator.git
cd salary-tax-calculator
```

The current main branch contains a JUnit 5-style test suite but declares JUnit 4 in its Maven configuration. The source directories also need to be reconciled with Maven's layout. Until those issues are addressed, a successful Maven build alone does not establish that tests were discovered or executed.

## CI/CD workflow

The original Jenkinsfile provides build and test stage placeholders. The intended pipeline after build configuration is corrected is:

```mermaid
flowchart LR
    A[Checkout branch] --> B[Compile]
    B --> C[Run JUnit tests]
    C --> D[Package artifact]
    D --> E[Publish test results]
```

## Collaboration and integration plan

1. Open or select an issue describing a real feature or fix.
2. Work on a separate branch and add or update tests.
3. Open a pull request with an explanation and test results.
4. Ask a teammate for review; address feedback and resolve conflicts.
5. Merge only when the change is reviewed and verified.

### Next milestones

- [ ] Fix Maven / JUnit configuration and verify test discovery.
- [ ] Replace Jenkins placeholder messages with real build and test commands.
- [ ] Review the existing salary-input pull request with its author.
- [ ] Integrate allowance and net-salary modules without discarding contributor history.
- [ ] Define a consistent salary calculation contract and add integration tests.
- [ ] Keep generated artifacts out of source control and publish a reproducible build.

The original team branches are intentionally retained for review and attribution.
