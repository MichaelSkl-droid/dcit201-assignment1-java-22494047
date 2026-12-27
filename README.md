# DCIT 201 Assignment 1

**Name:** Letsukuma Michael Seyram  
**Student ID:** 22494047  
**Repository:** https://github.com/MichaelSkl-droid/dcit201-assignment1-java-22494047

## Question 1: Encapsulation
### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 1000: true
Transfer 500 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Withdraw more than balance: false
Withdraw past daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 500.00
```

There is no setBalance() so that the balance can only change through deposit, withdraw and transfer, which check the rules. There is no getPin() so no other class can read the PIN. If balance were public, any code could set it to any value, even a negative one, and skip the PIN and daily limit checks.

## Question 2: Inheritance
### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Class hierarchy
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Compiler error
```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
getRegistrationNumber() is declared final in Vehicle, so Taxi is not allowed to override it.

## Question 3: Polymorphism
### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Arthur | Commission | GHS 2750.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 15000.00
Kwame Addo is on a fixed amount
```

Compile-time polymorphism: the two calculateBonus methods are overloaded, and the compiler chooses one from the arguments. Run-time polymorphism: the subclasses override calculatePay() and getRole(). Each employee shows the correct role although the array type is Employee[] because Java chooses the method from the actual object while the program runs.

## Question 4: Abstraction
### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Lecture moved to 2pm (GHS 0.05)
SMS to 0209876543: Exam reminder. Exam reminder. ... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are now available... (GHS 0.00)
FAILED: invalid Email recipient: kofi.ug.edu.gh
Push to tok_abc12345: Assignment due tonight (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-05 09:00
SMS to 0209876543 scheduled for 2027-01-05 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-05 09:00
```

### Compiler error
```
java: Notification is abstract; cannot be instantiated
```
Notification is abstract, so it cannot be instantiated. It has methods with no body that only a subclass can complete.

Notification is an abstract class because all notifications share fields and the send() method. Schedulable is an interface because it describes an ability that only some of them have.

## AI use
I used Claude (an AI tool). It explained to me what I was supposed to do. anytime i write a code and there is an error, it usually helps me identify the error and get back on track. after all that it gave me a skeletal template of how a README should look like and i followed that path to write this README