# DCIT 201 — Object-Oriented Programming Assignment 1

Name:  Seyab Desmond

Student ID:  22475297

Course:  DCIT 201 (University of Ghana)


---

## How to Compile & Run
Each question is in its own folder. From inside any question folder, run:

```bash
javac *.java
java <TestClassName>
```

## Question 1: Encapsulation
implemented `MoMoWallet.java` and `WalletTest.`java` demostrating encapsulation with private fields, input validation, a DAILY_LIMIT of 5000.0, PIN checks, transfer delegation, masked phone/PIN output, and a custom toString()

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

## Question 2: Inheritance — Transport Fares

Implemented a transport fare hierarchy sharing common vehicle fields and validation in `Vehicle`, with specialized fare calculations and details in Trotro, Taxi, IntercityBus, and VipBus, tested via VehicleTest.java.

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

When attempting to override `getRegistrationNumber()` in `Taxi`, Java rejects it because the method is declared `public final` in `Vehicle`:

```text
Taxi.java:27: error: get RegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
      ^
 overridden method is final
1 error
```

Explanation:  Marking a method `final` in `Vehicle` prevents any subclass from overriding it. this guarantees that vehicle registration retrival behavior remains unalterable across the inheritance hierachy for data integrity.




