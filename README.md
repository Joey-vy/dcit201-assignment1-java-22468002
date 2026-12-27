DCIT 201 Assignment 1 (Java)

Name: Nortey Joseph Nii Yeboah
Student ID: 22468002
Repository: https://github.com/Joey-vy/dcit201-assignment1-java-22468002

AI tool statement

I used AI to give me a general idea of what to do and when I had some wrongs I used it to help me correct and understand.

How to run

Each question is in its own folder and compiles on its own (no packages). It needs Java 16 or newer.

cd q1-encapsulation && javac *.java && java WalletTest
cd q2-inheritance   && javac *.java && java VehicleTest
cd q3-polymorphism  && javac *.java && java PayrollTest
cd q4-abstraction   && javac *.java && java NotificationTest


Question 1: Encapsulation (Mobile Money Wallet)

Output:

--- Deposits ---
Deposit 2000 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false

--- Withdrawals ---
Withdraw 100 with wrong PIN: false
Withdraw 300 with right PIN: true
Balance now: 1700.0

--- Transfer ---
Ama sends 500 to Kofi: true
Transfer to null: false
Transfer to herself: false
Transfer with wrong PIN: false

--- Withdrawal bigger than balance ---
Withdraw 10000: false

--- Daily limit ---
Withdraw 4000 (total today 4800): true
Withdraw 500 (would be 5300 > 5000): false
Withdraw 200 (exactly 5000 is allowed): true
Withdraw 1 more (over limit): false

--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 'abc' (invalid): false
Change PIN 1234 -> 5555: true
Old PIN no longer works: false

--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0.
Caught: Phone number must be 10 digits starting with 0.
Caught: PIN must be exactly 4 digits.

--- Final state ---
Ama Mensah (024****567): GHS 7000.00
Kofi Boateng (055****543): GHS 500.00
Ama transactions: 6
Kofi transactions: 1


Why no setBalance() and no getPin(), and what if balance were public?

setBalance() would let any code set the balance to any number without paying anything in, so the rules in deposit(), withdraw() and transfer() (positive amounts, correct PIN, enough money, daily limit) could be skipped. getPin() would let any code read the secret PIN. The wallet only needs to check a PIN someone gives it (pin.equals(...)), so nobody outside ever needs to see it.

If balance were public, anyone could write wallet.balance = 1000000; or wallet.balance = -50;. The balance could change with no transaction counted, the daily limit would mean nothing, and one bug anywhere in the program could silently break the money. With a private balance, the only way to change it is through methods that check the rules, so the bug can only be in one class.

Question 2: Inheritance (Transport Fares)

Output:

Fares for a 20.0 km trip
----------------------------------
Reg: GR-0001-24 | Capacity: 10
   Fare: GHS 33.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
   Fare: GHS 18.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
   Fare: GHS 42.00
Reg: AS-4321-22 | Capacity: 60 | Company: OA Travel
   Fare: GHS 50.00
Reg: GW-9999-25 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
   Fare: GHS 75.00

Reg: GT-1111-23 | Capacity: 4 | A/C: No
   Fare: GHS 35.00


Class hierarchy

Vehicle
 |-- Trotro
 |-- Taxi
 `-- IntercityBus
      `-- VipBus


Trying to override getRegistrationNumber() in Taxi (I added this method to a temporary copy of Taxi.java):

Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error


Explanation: In Vehicle, getRegistrationNumber() is declared final. A final method cannot be overridden by a subclass, so the compiler refuses. This is useful because the registration number should be the same for every vehicle type, and no subclass should be able to change what it returns.

Question 3: Polymorphism (Staff Payroll)

Output:

--- Staff ---
[S001] Esi Owusu | Role: Salaried | Pay: GHS 4500.00
[H002] Yaw Asare | Role: Hourly | Pay: GHS 3800.00
[C003] Abena Darko | Role: Commission | Pay: GHS 3500.00
[I004] Kwame Nkrumah Jr | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 13000.00

--- Bonus for Esi Owusu ---
Default bonus (10%): GHS 450.00
Bonus at 15%: GHS 675.00

--- describe() ---
Esi Owusu is on a fixed amount.
Yaw Asare worked 180.0 hours.
Abena Darko sold GHS 30000.00.
Kwame Nkrumah Jr is on a fixed amount.


Compile-time polymorphism (overloading): the two Payroll.calculateBonus(...) methods. They have the same name but different parameters, and the compiler picks the right one when the code is compiled, based on the arguments (calculateBonus(e) or calculateBonus(e, 15)).

Run-time polymorphism (overriding): calculatePay() and getRole() are overridden in HourlyEmployee, CommissionEmployee and Intern. When Payroll.totalPayroll() and Employee.toString() call them on an Employee variable, Java decides while the program is running which version to use, based on the real object.

Why each employee prints the correct role even though the array is Employee[]: The array type only says what kind of reference each slot holds. The objects inside are still HourlyEmployee, Intern, and so on. When toString() calls getRole(), Java uses dynamic method dispatch: it looks at the real object type at run time and calls that class's getRole(). That is why an Intern object prints "Intern" even though it is stored as an Employee.

Question 4: Abstraction (Student Notification Service)

Output:

--- sendAll() ---
[SMS] To: 0241234567 | Message: Lectures resume on Monday at 8... | Cost: GHS 0.05
[Email] To: student@st.ug.edu.gh | Message: Your timetable has been update... | Cost: GHS 0.00
[Push] To: tok_abc123xyz789 | Message: Quiz starts in 10 minutes. | Cost: GHS 0.00
FAILED: invalid recipient "12345" for SMS
FAILED: invalid recipient "not-an-email" for Email
FAILED: invalid recipient "tok_short" for Push
[SMS] To: 0551112222 | Message: Reminder: please complete your... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2026-12-25 09:00
Email to student@st.ug.edu.gh scheduled for 2026-12-25 09:00
SMS to 0551112222 scheduled for 2026-12-25 09:00
Scheduled: 3


Trying new Notification(...) in main (in a temporary BadMain.java):

BadMain.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error


Explanation: Notification is an abstract class, so it has abstract methods with no body (getChannel(), isValidRecipient(), getCost()). Java does not allow objects of a class that is not finished. You must create an object of a concrete subclass like SmsNotification, which fills in those methods.

Why Notification is an abstract class and Schedulable is an interface: Notification is a real kind of thing that all channels share: the recipient and message fields, the getters and the send() logic. An abstract class can hold that shared data and code and force each channel to fill in the parts that differ. Schedulable is only an ability ("can be scheduled") with no data. An interface fits that, and a class can implement it without being forced into one family. PushNotification is a Notification but is not Schedulable, and a class can extend only one class but implement many interfaces.