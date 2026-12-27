# DCIT 201 Assignment 1: Object-Oriented Programming in Java

- **Name:** Julius Epiphane Sessi
- **Student ID:** 22456462
- **Repository:** https://github.com/YOUR_GITHUB_USERNAME/dcit201-assignment1-java-22456462

## How to run

Java 16 or newer is needed, because Questions 3 and 4 use pattern matching with `instanceof`. Run each block from the top folder of the repository.

```
cd q1-encapsulation
javac *.java
java WalletTest
```

```
cd q2-inheritance
javac *.java
java VehicleTest
```

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Deposit 8000 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false
--- Withdrawals ---
Withdraw 100, wrong PIN: false
Withdraw 0: false
Withdraw 1000, correct PIN: true
--- Transfers ---
Transfer 500 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Ama's balance: 6500.0
Kofi's balance: 500.0
--- Balance and daily limit ---
Kofi withdraws 600 (more than balance): false
Ama withdraws 3500.01 (breaks limit): false
Ama transfers 4000 (breaks limit): false
Ama withdraws 3500 (exactly on limit): true
--- PIN change ---
Wrong old PIN: false
New PIN not 4 digits: false
Correct change: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final state ---
Ama Mensah (024****567): GHS 3000.00 | Transactions: 4
Kofi Boateng (020****543): GHS 450.00 | Transactions: 2
```

### Why there is no setBalance() and no getPin()

The balance should only change when money really moves. A `setBalance()` method would let any code set any amount and skip the checks in `deposit()` and `withdraw()`. The PIN is a secret, so other classes never need to read it. They pass a PIN in, and the wallet checks it. A `getPin()` method would let any code read the PIN and then use it to withdraw money.

### What could go wrong if balance were public

Any class could write `wallet.balance = 1000000;` or `wallet.balance = -50;`. There would be no PIN check and no daily limit check, and `transactionCount` and `withdrawnToday` would no longer match the balance.

### Notes

- A transfer counts as one transaction for the sender (through `withdraw()`) and one for the receiver (through `deposit()`).
- The assignment does not ask for a daily reset, so `withdrawnToday` only increases while the program runs.

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
   Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
   Fare for 20 km: GHS 48.00
Reg: GT-9012-22 | Capacity: 4 | A/C: No
   Fare for 20 km: GHS 40.00
Reg: AS-3456-24 | Capacity: 50 | Company: STC
   Fare for 20 km: GHS 70.00
Reg: GW-7890-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
   Fare for 20 km: GHS 105.00
Getters: AS-3456-24, 50 seats, STC
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

### Trying to override getRegistrationNumber() in Taxi

I added this method to `Taxi`, then removed it again so that the project compiles:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

Compiler error:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A `final` method is inherited, but a subclass cannot replace it, so the compiler rejects the new version. This guarantees that every vehicle reports its real registration number.

## Question 3: Polymorphism

### Output

```
--- Staff ---
S001 | Abena Osei | Salaried | GHS 4500.00
H002 | Kwame Asante | Hourly | GHS 3500.00
C003 | Efua Quaye | Commission | GHS 3500.00
I004 | Yaw Darko | Intern | GHS 1200.00
--- Total payroll ---
GHS 12700.00
--- Bonus for Abena Osei ---
Default 10%: GHS 450.00
At 15%: GHS 675.00
--- Descriptions ---
Abena Osei is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Quaye sold GHS 30000.00
Yaw Darko is on a fixed amount
```

### Compile-time polymorphism

The two `calculateBonus` methods in `Payroll` are overloaded: they have the same name but different parameters. The compiler chooses between them by looking at the arguments in the call.

### Run-time polymorphism

`calculatePay()` and `getRole()` are overridden in the subclasses (`Intern` overrides only `getRole()`). In `totalPayroll()`, the call `e.calculatePay()` runs the version that belongs to the actual object, and this is decided while the program runs. `toString()` works the same way because it calls `getRole()` and `calculatePay()`.

### Why each employee prints the correct role

`Employee[]` is only the type of the references in the array. Each object is still what it was created as, for example an `Intern`. When `toString()` calls `getRole()`, Java looks at the actual object and runs that class's version. This is called dynamic method dispatch.

## Question 4: Abstraction

### Output

```
Long SMS length: 205 characters
--- Send all ---
SMS to 0241234567: Lecture moved to 2pm (GHS 0.05)
SMS to 0209876543: Dear student, the end of semes... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your assignment results are no... (GHS 0.00)
Push to tok_abc12345: Library closes at 8pm today (GHS 0.00)
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: ama.mensah@gmail
FAILED: invalid Push recipient: tok_123
Total cost: GHS 0.15
--- Schedule all ---
SMS to 0241234567 scheduled for 2027-01-10 08:00
SMS to 0209876543 scheduled for 2027-01-10 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-10 08:00
```

### Trying new Notification(...) in main

I added this line to `main`, then removed it again so that the project compiles:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract. It has no code for `getChannel()`, `isValidRecipient()` and `getCost()`, so an object made directly from it would not know how to do these things. Only a subclass that supplies all three can be instantiated.

### Why Notification is an abstract class and Schedulable is an interface

SMS, email and push are all kinds of notification. They share the `recipient` and `message` fields, a constructor and the `send()` method. An abstract class can hold this shared code and state, and still leave the channel-specific methods to the subclasses.

`Schedulable` is an ability that only some notifications have. It has no fields and no shared code, only a method that must exist. As an interface, it can be added to SMS and email and left off push. A Java class can extend only one class but can implement many interfaces, so `SmsNotification` can extend `Notification` and also implement `Schedulable`.

## AI tool statement

I used an AI tool, Claude (by Anthropic), for this assignment. It wrote the first version of the Java classes, the test programs and this README, and it ran the programs to produce the output and compiler errors shown above.

TODO: say what you did yourself, for example what you ran, changed or tested. Delete this line when done.
