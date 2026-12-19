# Salary Tax Calculator

Collaborative Java classroom project for modular salary calculation, automated testing, and continuous integration. The improvement branch adapts the four original team modules into a single runnable CLI while preserving the original feature branches and their history.

> Educational prototype only. The fixed 10% gross-salary tax rate is a classroom assumption, not an official tax rule or payroll recommendation.

## Technology stack

Java 17, Maven, JUnit 5, Jenkins, GitHub Actions and Git/GitHub.

## Architecture

```mermaid
flowchart LR
    A[BasicSalary: validate input] --> B[AllowanceCalculator: HRA + DA + TA]
    B --> C[taxdeduction: 10% of gross]
    C --> D[NetSalary: gross - tax]
    D --> E[SalaryCalculator: result]
```

| Module | Calculation / responsibility | Original branch |
| --- | --- | --- |
| BasicSalary | Validate non-negative numeric input | [basicsalary](https://github.com/Avantika580/salary-tax-calculator/tree/basicsalary) |
| AllowanceCalculator | 20% HRA + 10% DA + 5% TA | [allowance-module](https://github.com/Avantika580/salary-tax-calculator/tree/allowance-module) |
| taxdeduction | 10% of basic salary plus allowance | [tax_deduction](https://github.com/Avantika580/salary-tax-calculator/tree/tax_deduction) |
| NetSalary | Gross minus tax, floored at zero | [member4-net-salary](https://github.com/Avantika580/salary-tax-calculator/tree/member4-net-salary) |

Amounts use BigDecimal with two-decimal HALF_UP rounding; total allowance and tax are rounded at the module boundary. Invalid values are rejected rather than replaced with a default salary.

## Build and run

Requires JDK 17+ and Maven 3.8+.

```bash
git clone https://github.com/Avantika580/salary-tax-calculator.git
cd salary-tax-calculator
git checkout improvement/maven-junit-ci
mvn -B -ntp clean verify
java -cp target/classes src.main.SalaryCalculator 10000
```

Expected result:

```text
Basic: 10000.00
Allowance: 3500.00
Gross: 13500.00
Tax: 1350.00
Net: 12150.00
```

Omit the argument to enter a salary interactively. The current source layout is retained for compatibility with the original project; Maven is explicitly configured to discover its JUnit test suite.

## Testing and CI

The JUnit suite covers original tax examples, the gross-tax formula, invalid values, allowance and net-salary logic, decimal amounts, zero, and end-to-end calculation. GitHub Actions runs Maven verification on JDK 17 and retains reports. Jenkins is configured for real Maven verification and publishing JUnit reports and the JAR; Jenkins execution requires a configured agent and has not been independently verified.

```mermaid
flowchart LR
    A[Checkout] --> B[Compile]
    B --> C[Run JUnit tests]
    C --> D[Package]
    D --> E[Publish results]
```

## Team contributions and collaboration

Credits reflect visible original branch history, not inferred contributor counts.

| Contributor | Recorded work |
| --- | --- |
| [Avantika Gurav](https://github.com/Avantika580) (also [avantikagurav-coder](https://github.com/avantikagurav-coder)) | Tax deduction, JUnit tests, Maven and Jenkins configuration |
| [esha801](https://github.com/esha801) | Basic salary input and [PR #1](https://github.com/Avantika580/salary-tax-calculator/pull/1) |
| [ManishaPatil21](https://github.com/ManishaPatil21) | Allowance calculator, Maven and JUnit tests |
| [manushrideshpande](https://github.com/manushrideshpande) | Basic salary updates, project structure and Jenkins changes on the net-salary branch |

Original team branches remain intact. The integrated code and tests are AI-assisted adaptations, not a merge of those original branch histories or a claim of additional teammate work. See [branches](https://github.com/Avantika580/salary-tax-calculator/branches), [PR #1](https://github.com/Avantika580/salary-tax-calculator/pull/1) (review requested changes), and [PR #2](https://github.com/Avantika580/salary-tax-calculator/pull/2) (proposed integration).

Before merging, request independent teammate review, resolve any remaining conflicts, and confirm passing CI. Use feature branches and genuine pull requests for future work.
