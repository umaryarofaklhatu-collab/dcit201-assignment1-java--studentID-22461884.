# DCIT 201: Assignment 1 — Object-Oriented Programming Principles in Java

## Student Details
- **Name:** Umar Fakihatu Yaro
- **Student ID:** 22461884
- **Public Repository:** `https://github.com/umaryarofaklhatu-collab/dcit201-assignment1-java-22461884`

---

## How to Run Each Question

Each question is in its own folder with no `package` statements, so each compiles and runs independently from inside its folder:

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 (`WalletTest`)
```text
Initial wallets:
  Ama Mensah (024****567): GHS 0.00
  Kojo Boateng (055****543): GHS 0.00

Valid deposit GHS 6000 to Ama: true
Invalid deposit GHS -100 to Ama: false
Withdraw GHS 200 with wrong PIN: false
Withdraw GHS 1500 with correct PIN: true
Transfer GHS 2000 from Ama to Kojo: true
Transfer GHS 100 from Ama to herself: false
Transfer GHS 100 to null: false
Kojo withdraws GHS 2500 (exceeds balance): false
Ama withdraws GHS 1600 (breaks daily limit): false
Ama changes PIN with wrong old PIN: false
Ama changes PIN to 5678: true
Ama withdraws GHS 500 with new PIN: true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

Final wallets:
  Ama Mensah (024****567): GHS 2000.00 | Transactions: 4
  Kojo Boateng (055****543): GHS 2000.00 | Transactions: 1
```

### Question 2 (`VehicleTest`)
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00
Reg: GT-2020-22 | Capacity: 45 | Company: STC
  Fare for 20 km: GHS 55.00
Reg: GN-9999-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 82.50
```

### Question 3 (`PayrollTest`)
```text
Staff Payroll:
  STF-001 | Kofi Mensah | Salaried | Pay: GHS 4500.00
  STF-002 | Abena Osei | Hourly | Pay: GHS 4562.50
  STF-003 | Yaw Asante | Commission | Pay: GHS 3200.00
  INT-004 | Esi Owusu | Intern | Pay: GHS 1200.00

Total Payroll: GHS 13462.50

Bonus for Yaw Asante (default 10%): GHS 320.00
Bonus for Yaw Asante (15%): GHS 480.00

Employee Descriptions:
  Kofi Mensah is on a fixed amount of GHS 4500.00.
  Abena Osei worked 175.0 hours.
  Yaw Asante sold GHS 15000.00.
  Esi Owusu is on a fixed amount of GHS 1200.00.
```

### Question 4 (`NotificationTest`)
```text
Sending all notifications:
[SMS] To: 0241234567 | Message: "Class moved to Room NNB 2." | Cost: GHS 0.05
[SMS] To: 0551112222 | Message: "Reminder from DCIT 201: Assign..." | Cost: GHS 0.10
[Email] To: fakiha@ug.edu.gh | Message: "Your lab results have been pos..." | Cost: GHS 0.00
[Push] To: tok_abc1234567 | Message: "New announcement in DCIT 201." | Cost: GHS 0.00
FAILED [Email] Invalid recipient: not-an-email

Total Cost (valid notifications): GHS 0.15

Scheduling valid schedulable notifications:
[SMS] Scheduled for 2026-12-30 09:00 -> 0241234567
[SMS] Scheduled for 2026-12-30 09:00 -> 0551112222
[Email] Scheduled for 2026-12-30 09:00 -> fakiha@ug.edu.gh
```

---

## "In Your README" Answers

### Question 1: Encapsulation
**Why are there no `setBalance()` and no `getPin()` methods? What could go wrong if `balance` were public?**

- There is no `setBalance()` because a wallet balance should only ever change through controlled operations (`deposit()`, `withdraw()`, and `transfer()`) that enforce business rules such as rejecting negative amounts, checking the PIN, preventing overdrafts, enforcing the daily withdrawal limit (`GHS 5000.00`), and updating `transactionCount` and `withdrawnToday`.
- There is no `getPin()` because a PIN is sensitive security information. Exposing it outside the class would allow any external code to read the user's PIN and bypass authentication.
- If `balance` were `public`, any code outside `MoMoWallet` could directly set it to an arbitrary value (for example, `wallet.balance = 1_000_000;` or `wallet.balance = -500;`). This would completely bypass PIN verification, overdraft checks, the daily withdrawal limit, and transaction counting, breaking the integrity of the wallet.

### Question 2: Inheritance
**Class hierarchy diagram:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Compiler error when trying to override `getRegistrationNumber()` in `Taxi`:**
```text
Taxi.java:7: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**
In `Vehicle`, `getRegistrationNumber()` is declared with the `final` modifier. A `final` method cannot be overridden by any subclass. This guarantees that every vehicle subclass preserves the exact, unmodified registration number behavior defined in `Vehicle`.

### Question 3: Polymorphism
**Compile-time vs. run-time polymorphism in the code:**
- **Compile-time polymorphism (method overloading):** The two `Payroll.calculateBonus` methods — `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` — share the same name but have different parameter lists. The Java compiler chooses which version to call at compile time based on the arguments passed.
- **Run-time polymorphism (method overriding & dynamic dispatch):** In `PayrollTest`, the array is typed as `Employee[]`, yet calling `System.out.println(e)` (which invokes `toString()` -> `getRole()` and `calculatePay()`), `Payroll.totalPayroll(staff)` (which calls `e.calculatePay()`), and `Payroll.describe(e)` all behave according to each object's actual subclass type (`Employee`, `HourlyEmployee`, `CommissionEmployee`, or `Intern`).

**Why each employee prints the correct role even though the array type is `Employee[]`:**
The array type `Employee[]` only determines the reference type at compile time. At run time, the JVM looks at the actual object stored in each slot of the array and uses dynamic method dispatch to invoke the overridden `getRole()` (and `calculatePay()`) method of that object's real class. Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, each subclass automatically displays its own role and calculated pay.

### Question 4: Abstraction
**Compiler error when trying `new Notification(...)` in `main`:**
```text
NotificationErrorTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

**Explanation:**
`Notification` is declared `abstract` because it represents a general concept rather than a specific delivery channel — it leaves `getChannel()`, `isValidRecipient()`, and `getCost()` without implementations. Java prevents instantiating abstract classes directly because an object must have complete implementations for all of its methods.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**
- `Notification` is an **abstract class** because every notification shares common state (`private final String recipient`, `private final String message`), a constructor, getters, and a concrete `final send()` template method that defines the shared sending logic while letting subclasses fill in channel-specific details. This captures an **"is-a"** relationship (`SmsNotification` *is a* `Notification`).
- `Schedulable` is an **interface** because scheduling is an optional **capability** that not all notifications share: `SmsNotification` and `EmailNotification` can be scheduled, whereas `PushNotification` cannot. Using an interface lets classes opt in to a shared contract (`schedule(String dateTime)`) without forcing every subclass of `Notification` to inherit it.

---

## Statement on AI Tool Use
I used an AI coding assistant to help draft, structure, and verify the Java classes, test programs, and README documentation for this assignment. I reviewed the code, compiler errors, and outputs to make sure I understand how every class and method works and can explain them in the lab demo.
