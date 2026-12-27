# DCIT 201 — Object-Oriented Programming Assignment 1

Name:  Seyab Desmond

Student ID:  22475297

Course:  DCIT 201 (University of Ghana)

link to public git repo:  (https://github.com/EquiLycx/dcit201-assignment1-java-22475297)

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

## Question 3: Polymorphism - Staff Payroll
Implemented Employee.java, HourlyEmployee.java, CommissionEmployee.java, Intern.java, Payroll.java, and PayrollTest.java using an Employee[] array to process four staff types polymorphically.

## How to compile and run
```bash
$ cd q3-polymorphism
$ javac *.java
$ java PayrollTest
```

### Compile-Time Polymorphism (Method Overloading)
```java
Payroll.calculateBonus(Employee e) // 10% default bonus
Payroll.calculateBonus(Employee e, double percent) // custom %  bonus
```

### Run-Time Polymorphism (Method Overriding)
```java
for (Employee e : staff) {
    System.out.println(e); // calls overridden getRole() & calculatePay
}
```

### Why Each Employee Prints the Correct Role in Employee[]
Even though the array reference type is Employee[], java stores the concrete subclass instance in each slot. At runtime, dynamic dispatch invokes each object's overridden getRole() and calculatePay() methods, ensuring the correct role and pay are displayed.

## Question 4: Abstraction — Student Notification Service
Implemented Notification.java, Schedulable.java, SmsNotification.java, EmailNotification.java, PushNotification.java, NotificationService.java, and NotificationTest.java.

## How to Compile & Run
```bash
$ cd q4-abstraction
$ javac *.java
$ java NotificationTest
```

### Attempting new Notification(...) in main
```text
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated 
Notification n = new Notification("test", "msg");
  ^
1 error
```

Explanation: Abstract classes cannot be instantiated directly because they may contain incomplete abstract methods and represent shared templates rather than concrete objects.

### Abstract Class vs. Interface

Notification is an abstract class because it holds shared state (recipient, message), common getters, validation, and the final send() template method. Schedulable is an interface because scheduling is an optional capability implemented by SmsNotification and EmailNotification, while PushNotification is not schedulable.

## AI Usage Statement.
I use AI in this assignment to help structure and format the README, as well as to solve some code errors i encounted.





