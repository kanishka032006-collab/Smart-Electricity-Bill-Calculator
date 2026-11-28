# Smart Electricity Bill Calculator

A complete, beginner-level Core Java console application developed strictly using the fundamental concepts covered in **Java Module 1**.

The system collects customer and smart meter details, calculates tiered electricity consumption charges, applies surcharges, taxes, subsidies, and prompt payment discounts, and prints a formatted utility invoice.

---

## 📁 Project Structure (3 Files Only)

As requested, the project is structured simply into **3 Java source files**:

```
module_1,2/
│
├── Customer.java         # Customer entity, primitive types, static counter, instance variables, scope demo
├── BillCalculator.java   # Billing logic, constants, progressive slabs, operators, type casting, bitwise flags
├── Main.java             # Entry point, interactive console & automated demo modes, invoice generator
└── README.md             # Project documentation, Module 1 mapping, and VS Code run instructions
```

---

## 📚 Module 1 Topics & Implementation Mapping

Every single topic from Module 1 is implemented and explained in the source code:

| # | Module 1 Topic | Implementation Details | File & Location |
|---|---|---|---|
| **1** | **Variables and Constants** | `unitsConsumed`, `grossBill`, `FIXED_METER_CHARGE`, `TAX_RATE`, `GOVERNMENT_SUBSIDY`, `UTILITY_PROVIDER` | `BillCalculator.java`, `Customer.java` |
| **2** | **Declaration, Initialization & Assignment** | Explicit variable declaration, initialization in constructors, assignment & reassignment | `Customer.java` (lines 50-70), `Main.java` |
| **3** | **Primitive Data Types (All 8)** | • `byte`: `connectionPhase` (1 or 3 phase)<br>• `short`: `billingCycleDays` (30 days)<br>• `int`: `customerId`, `unitsConsumed`<br>• `long`: `meterSerialNumber` (12-digit number with `L`)<br>• `float`: `fuelSurchargeRate` (0.05f with `f`)<br>• `double`: `baseEnergyCharge`, `netPayable`<br>• `char`: `categoryCode` ('D' for Domestic, 'C' for Commercial)<br>• `boolean`: `isAutoPayEnabled`, `isDiscountEligible` | `Customer.java` (lines 35-50), `BillCalculator.java` |
| **4** | **Non-Primitive Data Types** | • `String`: `customerName`, `categoryDescription`<br>• `Arrays`: `SLAB_RATES[]`, `SLAB_DESCRIPTIONS[]`, `pastConsumptionHistory[]`, `slabBreakdown[]` | `Customer.java`, `BillCalculator.java` (lines 40-50) |
| **5** | **Type Casting (Implicit & Explicit)** | • **Implicit (Widening)**: `int` units to `double` in calculations, `byte` to `int`<br>• **Explicit (Narrowing)**: `(int) Math.round(netPayable)`, `(int) (netPayable / 10.0)` for loyalty points, `(short) units` | `BillCalculator.java` (`demonstrateTypeCasting`), `Main.java` |
| **6** | **Local, Instance & Static Variables** | • `static int totalCustomers` (tracks total customers across all instances)<br>• Instance variables (`customerName`, `customerId`, etc.)<br>• Local variables inside methods (`remainingUnits`, `subtotal`, `taxAmount`) | `Customer.java`, `BillCalculator.java` |
| **7** | **final Keyword** | Used for defining immutable constants: `public static final double FIXED_METER_CHARGE`, `TAX_RATE`, `UTILITY_PROVIDER` | `BillCalculator.java`, `Customer.java` |
| **8** | **Variable Scope and Lifetime** | Class/Static scope (application lifetime), Instance scope (object lifetime), Method scope (local variables), Block scope (nested `{ ... }` blocks) | `Customer.java` (`demonstrateVariableScope`) |
| **9** | **Naming Conventions** | PascalCase for classes (`Customer`, `BillCalculator`, `Main`), camelCase for variables/methods (`customerName`, `calculateTax`), UPPER_SNAKE_CASE for constants (`FIXED_METER_CHARGE`) | All 3 files |
| **10** | **Arithmetic Operators** | `+` (addition & String concatenation), `-` (deducting discounts/subsidies), `*` (units × rate), `/` (daily average units), `%` (modulus for billing cycles) | `BillCalculator.java`, `Main.java` |
| **11** | **Relational Operators** | `>`, `<`, `>=`, `<=`, `==`, `!=` used for slab threshold comparisons, discount eligibility, and category matching | `BillCalculator.java` |
| **12** | **Logical Operators** | `&&` (Logical AND), `||` (Logical OR), `!` (Logical NOT) for compound conditions | `BillCalculator.java` (lines 80-150) |
| **13** | **Assignment Operators** | Simple assignment (`=`) and compound assignment (`+=`, `-=`, `*=`, `/=`, `%=`) | `BillCalculator.java` (`demonstrateAssignmentAndUnaryOperators`) |
| **14** | **Unary Operators** | `++` (prefix & postfix increment), `--` (prefix & postfix decrement), `+`, `-`, `!`, `~` | `Customer.java` (`totalCustomers++`), `BillCalculator.java` |
| **15** | **Bitwise Operators** | Digital smart meter status flags: `&` (test flag), `\|` (combine flags), `^` (toggle flag), `~` (invert flag) | `BillCalculator.java` (`demonstrateBitwiseAndShiftOperators`) |
| **16** | **Shift Operators** | `<<` (fast multiply by $2^n$), `>>` (signed right shift / divide by $2^n$), `>>>` (unsigned right shift) | `BillCalculator.java` (`demonstrateBitwiseAndShiftOperators`) |
| **17** | **Ternary Operator** | `(condition) ? expr1 : expr2` used for discount eligibility, category evaluation, and slab division | `BillCalculator.java` (lines 65, 120, 140) |
| **18** | **Operator Precedence & Associativity** | Parentheses `()` > Multiplicative `* / %` > Additive `+ -` > Relational > Logical > Ternary > Assignment | `BillCalculator.java` (`demonstrateOperatorPrecedence`) |

---

## ⚡ Electricity Tariff Slab Rates

The application uses progressive tiered billing:

| Consumption Slab | Units Range | Rate per Unit ($) |
|---|---|---|
| **Slab 1** | 0 to 100 units | **$1.50** |
| **Slab 2** | 101 to 200 units | **$2.50** |
| **Slab 3** | 201 to 300 units | **$4.00** |
| **Slab 4** | Above 300 units | **$6.50** |

### Additional Charges & Discounts:
- **Fixed Meter Service Charge**: $50.00
- **Fuel Surcharge**: 5% of base energy charge
- **Commercial Surcharge**: 12% premium for commercial connections ('C')
- **Electricity Duty / Tax**: 8% on subtotal
- **Government Subsidy**: -$35.00 rebate for Domestic consumers consuming ≤ 100 units
- **Auto-Pay / Early Bird Discount**: 5% discount on gross bill for Auto-Pay enrolled users or domestic usage ≤ 200 units

---

## 🚀 How to Run the Project in VS Code

### Prerequisites:
Make sure you have a Java Development Kit (JDK 8 or higher) installed on your system. If not already installed, download [OpenJDK / Eclipse Adoptium Temurin](https://adoptium.net/).

### Steps in Visual Studio Code:
1. **Open the Project Folder in VS Code**:
   - Open VS Code.
   - Click **File** -> **Open Folder...**
   - Select the `module_1,2` folder (`c:\Users\DELL\Desktop\module_1,2`).

2. **Open the Integrated Terminal**:
   - In VS Code, press ``Ctrl + ` `` (Backtick) or go to menu **Terminal** -> **New Terminal**.

3. **Compile the 3 Java Files**:
   ```bash
   javac Customer.java BillCalculator.java Main.java
   ```
   *(Or simply `javac *.java`)*

4. **Run the Application**:
   ```bash
   java Main
   ```

5. **Choose Execution Mode**:
   - Enter `1` for **Interactive Mode** to type your own custom consumer inputs.
   - Enter `2` (or press **Enter**) for **Automated Demonstration Mode** which automatically processes two full test cases (Domestic and Commercial) and prints in-depth verifications of all 18 Module 1 concepts.

---

## 📋 Sample Output

### Scenario 1: Domestic Lifeline Consumer (95 Units)
```text
======================================================================
                 SMART ELECTRICITY BILLING INVOICE                    
                   Smart Power Corporation Ltd.
======================================================================
Bill Reference No      : BILL-2026-1001
Customer ID            : 1001
Customer Name          : Priya Sharma
Tariff Category        : Domestic (Code: 'D')
Connection Type        : 1-Phase AC Connection
Meter Serial Number    : 987654321012
Consumption Category   : Domestic: Lifeline Consumer (Subsidy Eligible)
Billing Cycle Period   : 30 Days
----------------------------------------------------------------------
                       CONSUMPTION BREAKDOWN                          
----------------------------------------------------------------------
Total Units Consumed   : 95 kWh
Daily Average Usage    : 3.17 kWh/day
- Slab 1 (0 to 100 units)   : $  142.50
- Slab 2 (101 to 200 units) : $    0.00
- Slab 3 (201 to 300 units) : $    0.00
- Slab 4 (Above 300 units)  : $    0.00
----------------------------------------------------------------------
                          CHARGES BREAKDOWN                           
----------------------------------------------------------------------
Total Base Energy Charges     : $   142.50
Fixed Meter Service Charge    : $    50.00
Fuel Surcharge Adjustment     : $     7.13 (at 5.0%)
Commercial Tariff Premium     : $     0.00
----------------------------------------------------------------------
Subtotal (Energy + Fixed)     : $   199.63
Electricity Duty / Tax (8.0%) : $    15.97
----------------------------------------------------------------------
Gross Bill Amount             : $   215.60
Government Subsidy Rebate (-) : $    35.00
Auto-Pay / Prompt Discount (-) : $    10.78 (Eligible: true)
Previous Outstanding Balance  : $     0.00
----------------------------------------------------------------------
TOTAL NET PAYABLE AMOUNT      : $   169.82
Rounded Integer Payable (Cast): $ 170
Loyalty Reward Points Earned  : 16 Points
======================================================================
```

### Scenario 2: Commercial Enterprise Consumer (440 Units)
```text
======================================================================
                 SMART ELECTRICITY BILLING INVOICE                    
                   Smart Power Corporation Ltd.
======================================================================
Bill Reference No      : BILL-2026-1002
Customer ID            : 1002
Customer Name          : Apex Tech Innovations Ltd.
Tariff Category        : Commercial (Code: 'C')
Connection Type        : 3-Phase AC Connection
Meter Serial Number    : 987654322045
Consumption Category   : Commercial: Heavy Commercial Consumer
Billing Cycle Period   : 30 Days
----------------------------------------------------------------------
                       CONSUMPTION BREAKDOWN                          
----------------------------------------------------------------------
Total Units Consumed   : 440 kWh
Daily Average Usage    : 14.67 kWh/day
- Slab 1 (0 to 100 units)   : $  150.00
- Slab 2 (101 to 200 units) : $  250.00
- Slab 3 (201 to 300 units) : $  400.00
- Slab 4 (Above 300 units)  : $  910.00
----------------------------------------------------------------------
                          CHARGES BREAKDOWN                           
----------------------------------------------------------------------
Total Base Energy Charges     : $  1710.00
Fixed Meter Service Charge    : $    50.00
Fuel Surcharge Adjustment     : $    85.50 (at 5.0%)
Commercial Tariff Premium     : $   205.20
----------------------------------------------------------------------
Subtotal (Energy + Fixed)     : $  2050.70
Electricity Duty / Tax (8.0%) : $   164.06
----------------------------------------------------------------------
Gross Bill Amount             : $  2214.76
Government Subsidy Rebate (-) : $     0.00
Auto-Pay / Prompt Discount (-) : $     0.00 (Eligible: false)
Previous Outstanding Balance  : $   150.00
----------------------------------------------------------------------
TOTAL NET PAYABLE AMOUNT      : $  2364.76
Rounded Integer Payable (Cast): $ 2365
Loyalty Reward Points Earned  : 236 Points
======================================================================
```

---

## 🧪 Module 1 Technical Concept Demonstrations Output

When executed, the program runs specialized diagnostic methods verifying all Java language mechanics:

```text
------------------------------------------------------------
     TOPIC 5: TYPE CASTING (IMPLICIT & EXPLICIT) DEMO       
------------------------------------------------------------
1. Implicit Casting (Widening):
   int units (95) -> double: 95.0
   byte phase (1) -> int: 1

2. Explicit Casting (Narrowing):
   double final bill (285.75) -> (int): 285
   Calculated Loyalty Reward Points (int): 28
   int units (95) explicitly cast to short: 95
------------------------------------------------------------

------------------------------------------------------------
        TOPIC 8: VARIABLE SCOPE & LIFETIME DEMO             
------------------------------------------------------------
   [Scope Demo] Local variable (Method Scope) = 100
   [Scope Demo] Nested Block Scope variable = 50
   [Scope Demo] Accessing method scope inside block = 150
   [Scope Demo] Exited block scope. methodScopeVariable is still alive = 100
------------------------------------------------------------

------------------------------------------------------------
   TOPIC 13 & 14: ASSIGNMENT & UNARY OPERATORS DEMO         
------------------------------------------------------------
Initial Value                    : 100.0
After Addition Assignment (+= 50): 150.0
After Subtraction Assignment (-=20): 130.0
After Multiplicative Assignment (*=1.10): 143.0
After Division Assignment (/= 2.0): 71.5
After Modulus Assignment (47 %= 10): 7

Unary Operators Demonstration:
Initial counter = 10
Postfix increment (counter++) = 10
After postfix increment, counter = 11
Prefix increment (++counter) = 12
Postfix decrement (counter--) = 12
Prefix decrement (--counter) = 10
Unary Plus (+25) = 25, Unary Minus (-25) = -25
Logical Complement (!true) = false
Bitwise Complement (~5) = -6
------------------------------------------------------------

------------------------------------------------------------
   TOPIC 15 & 16: BITWISE & SHIFT OPERATORS (SMART METER)   
------------------------------------------------------------
Current Meter Flag Mask (int)    : 3 (Binary: 11)
Bitwise AND (&) Diagnostic Tests:
 - Meter Online Status (& 1)     : ONLINE
 - Auto-Pay Enrolled   (& 2)     : YES
 - Solar Grid Export   (& 4)     : INACTIVE
 - Off-Peak Saver Plan (& 8)     : INACTIVE

Bitwise OR (|) Combination:
 Combined Flags (1 | 2 | 4)      : 7 (Binary: 111)

Bitwise XOR (^) Toggle Test:
 Original Flags                  : 3
 After Toggling Solar Flag (^)   : 7

Bitwise NOT (~) Inversion:
 Inverted FLAG_METER_ONLINE (~1) : -2

Shift Operators Demonstration:
 Left Shift (1 << 3) [Multiply 2^3] : 8
 Signed Right Shift (95 >> 1) [Fast Divide by 2] : 47 kWh
 Unsigned Right Shift (-16 >>> 2)    : 1073741820
------------------------------------------------------------

------------------------------------------------------------
   TOPIC 18: OPERATOR PRECEDENCE & ASSOCIATIVITY DEMO       
------------------------------------------------------------
Formula 1: a + b * c  (Multiplication before Addition)
   100.0 + 20.0 * 5.0            = 200.0
Formula 2: (a + b) * c (Parentheses override Precedence)
   (100.0 + 20.0) * 5.0          = 600.0
Complex Expression: base + fixed + base * fuelRate - discount
   500.0 + 50.0 + 500.0 * 0.05 - 25.0 = 550.0
Right-to-Left Assignment Associativity (x = y = z = 40): x=40, y=40, z=40
------------------------------------------------------------
```

