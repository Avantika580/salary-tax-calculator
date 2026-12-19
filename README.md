# Salary Tax Calculator

Collaborative Java classroom project implementing salary calculation, automated testing, and continuous integration. The main branch contains a runnable CLI integrating the four original team modules. Original feature branches and contribution history remain available.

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

Omit the argument to enter a salary interactively. Maven is explicitly configured for the current source and test layout.

## Testing and CI

JUnit tests cover original tax examples, the gross-tax formula, invalid values, allowance and net-salary logic, decimals, zero and end-to-end calculations. GitHub Actions runs Maven verification on JDK 17, checks the CLI example, and retains test reports. [PR #1 CI](https://github.com/Avantika580/salary-tax-calculator/actions/runs/50456757960) verified 13 tests with no failures or errors. Jenkins is configured for Maven verification and publication of reports and JAR; execution requires a configured Jenkins agent and has not been independently verified.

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

[PR #2](https://github.com/Avantika580/salary-tax-calculator/pull/2) integrated the modules with AI-assisted maintenance and verified CI. [PR #1](https://github.com/Avantika580/salary-tax-calculator/pull/1) was merged after resolving conflicts and repairing the input tests, preserving the teammate's commits. The owner authorized both merges without independent teammate approval; no peer approval is claimed. Other original branches remain available for historical attribution. See [branches](https://github.com/Avantika580/salary-tax-calculator/branches), [pull requests](https://github.com/Avantika580/salary-tax-calculator/pulls?q=is%3Apr) and [Actions](https://github.com/Avantika580/salary-tax-calculator/actions).
