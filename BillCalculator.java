/**
 * Project Name: Smart Electricity Bill Calculator
 * File: BillCalculator.java
 * 
 * Module 1 Concepts Demonstrated:
 * - Topic 1: Variables and Constants
 * - Topic 2: Variable Declaration, Initialization and Assignment
 * - Topic 3: Primitive Data Types (byte, short, int, long, float, double, char, boolean)
 * - Topic 4: Non-Primitive Data Types (Arrays, String)
 * - Topic 5: Implicit and Explicit Type Casting
 * - Topic 6: Local, Instance and Static Variables
 * - Topic 7: final Keyword
 * - Topic 8: Variable Scope and Lifetime
 * - Topic 9: Naming Conventions
 * - Topic 10: Arithmetic Operators (+, -, *, /, %)
 * - Topic 11: Relational Operators (>, <, >=, <=, ==, !=)
 * - Topic 12: Logical Operators (&&, ||, !)
 * - Topic 13: Assignment Operators (=, +=, -=, *=, /=, %=)
 * - Topic 14: Unary Operators (++, --, +, -, !, ~)
 * - Topic 15: Bitwise Operators (&, |, ^, ~)
 * - Topic 16: Shift Operators (<<, >>, >>>)
 * - Topic 17: Ternary Operator (? :)
 * - Topic 18: Operator Precedence and Associativity
 */

public class BillCalculator {

    // =========================================================================
    // TOPIC 1 & 7: CONSTANTS USING final KEYWORD & NAMING CONVENTIONS
    // Constants are declared as static final with UPPER_SNAKE_CASE
    // =========================================================================
    public static final double FIXED_METER_CHARGE = 50.00;              // Fixed monthly rental charge
    public static final double GOVERNMENT_SUBSIDY = 35.00;              // Subsidy for low-consumption domestic
    public static final double TAX_RATE = 0.08;                         // 8% Regulatory GST / Electricity Duty
    public static final double AUTO_PAY_DISCOUNT_PERCENT = 0.05;        // 5% Auto-Pay / Early Bird Rebate
    public static final double COMMERCIAL_SURCHARGE_RATE = 0.12;        // 12% Commercial tariff premium
    public static final int SUBSIDY_UNIT_THRESHOLD = 100;               // Maximum units eligible for subsidy

    // Smart Meter Bitmask Flags (Topic 15: Bitwise representation)
    public static final int FLAG_METER_ONLINE   = 1;  // 0001 in binary: Meter is transmitting live
    public static final int FLAG_AUTO_PAY       = 2;  // 0010 in binary: Auto-debit payment active
    public static final int FLAG_SOLAR_EXPORT   = 4;  // 0100 in binary: Solar net-metering active
    public static final int FLAG_OFF_PEAK_SAVER = 8;  // 1000 in binary: Off-peak smart tariff opted

    // =========================================================================
    // TOPIC 4: NON-PRIMITIVE DATA TYPES - ARRAYS
    // Predefined unit rates and descriptions for tiered consumption slabs
    // =========================================================================
    public static final double[] SLAB_RATES = {1.50, 2.50, 4.00, 6.50};
    public static final String[] SLAB_DESCRIPTIONS = {
        "Slab 1 (0 to 100 units)   ",
        "Slab 2 (101 to 200 units) ",
        "Slab 3 (201 to 300 units) ",
        "Slab 4 (Above 300 units)  "
    };

    // =========================================================================
    // TOPIC 10, 11, 12, 17: CALCULATE PROGRESSIVE BASE ENERGY CHARGE
    // Uses Arithmetic, Relational, Logical, and Assignment Operators
    // =========================================================================
    /**
     * Calculates base energy charge using a tiered slab system.
     * Tier 1: First 100 units @ $1.50/unit
     * Tier 2: Next 100 units (101-200) @ $2.50/unit
     * Tier 3: Next 100 units (201-300) @ $4.00/unit
     * Tier 4: Above 300 units @ $6.50/unit
     *
     * @param units Total units consumed (kWh)
     * @param slabBreakdown Array of size 4 to store charges incurred in each slab
     * @return Total base energy charge
     */
    public double calculateBaseEnergyCharge(int units, double[] slabBreakdown) {
        // TOPIC 6 & 8: Local variable (Method Scope)
        double totalEnergyCharge = 0.0;
        int remainingUnits = units;

        // Slab 1: 0 - 100 units
        // TOPIC 11: Relational Operator (>) & TOPIC 17: Ternary Operator
        int slab1Units = (remainingUnits > 100) ? 100 : remainingUnits;
        // TOPIC 5: Implicit Type Casting (int slab1Units promoted to double during multiplication)
        slabBreakdown[0] = slab1Units * SLAB_RATES[0];
        // TOPIC 13: Compound Assignment Operator (+=)
        totalEnergyCharge += slabBreakdown[0];
        // TOPIC 13: Compound Assignment (-=)
        remainingUnits -= slab1Units;

        // Slab 2: 101 - 200 units
        // TOPIC 11 & 12: Relational (>) and Logical AND (&&) check
        if (remainingUnits > 0) {
            int slab2Units = (remainingUnits > 100) ? 100 : remainingUnits;
            slabBreakdown[1] = slab2Units * SLAB_RATES[1];
            totalEnergyCharge += slabBreakdown[1];
            remainingUnits -= slab2Units;
        } else {
            slabBreakdown[1] = 0.0;
        }

        // Slab 3: 201 - 300 units
        if (remainingUnits > 0) {
            int slab3Units = (remainingUnits > 100) ? 100 : remainingUnits;
            slabBreakdown[2] = slab3Units * SLAB_RATES[2];
            totalEnergyCharge += slabBreakdown[2];
            remainingUnits -= slab3Units;
        } else {
            slabBreakdown[2] = 0.0;
        }

        // Slab 4: Above 300 units
        if (remainingUnits > 0) {
            slabBreakdown[3] = remainingUnits * SLAB_RATES[3];
            totalEnergyCharge += slabBreakdown[3];
        } else {
            slabBreakdown[3] = 0.0;
        }

        return totalEnergyCharge;
    }

    // =========================================================================
    // TOPIC 10, 11, 12, 18: CALCULATE ADDITIONAL CHARGES
    // Demonstrates Arithmetic operators, Relational, Logical, and Precedence
    // =========================================================================
    /**
     * Calculates fixed charges, fuel adjustment, commercial premium, and taxes.
     */
    public double calculateFuelSurcharge(double baseEnergyCharge, float fuelRate) {
        // TOPIC 5: Implicit casting: float fuelRate is promoted to double when multiplied with double
        return baseEnergyCharge * fuelRate;
    }

    public double calculateCommercialSurcharge(double baseEnergyCharge, char categoryCode) {
        // TOPIC 11 & 12: Relational (==) and Logical OR (||)
        boolean isCommercial = (categoryCode == 'C' || categoryCode == 'c');
        // TOPIC 17: Ternary operator
        return isCommercial ? (baseEnergyCharge * COMMERCIAL_SURCHARGE_RATE) : 0.0;
    }

    public double calculateTax(double subtotal) {
        // TOPIC 10 & 18: Arithmetic multiplication with constant
        return subtotal * TAX_RATE;
    }

    // =========================================================================
    // TOPIC 11, 12, 17: CHECK DISCOUNT ELIGIBILITY & SUBSIDY
    // =========================================================================
    /**
     * Checks if a customer is eligible for prompt payment discount.
     * Criteria: Units <= 200 for domestic consumers OR customer has enabled Auto-Pay.
     */
    public boolean checkDiscountEligibility(int units, char categoryCode, boolean isAutoPay) {
        // TOPIC 11 (<=, ==) & TOPIC 12 (&&, ||)
        boolean isDomestic = (categoryCode == 'D' || categoryCode == 'd');
        boolean isLowToModerateConsumer = (units <= 200);

        // Customer is eligible if (Domestic AND moderate usage) OR (Auto-Pay is active)
        return (isDomestic && isLowToModerateConsumer) || isAutoPay;
    }

    /**
     * Calculates prompt payment / Auto-Pay discount amount.
     */
    public double calculateDiscount(double grossBill, boolean isEligible) {
        // TOPIC 17: Ternary Operator
        return isEligible ? (grossBill * AUTO_PAY_DISCOUNT_PERCENT) : 0.0;
    }

    /**
     * Calculates government welfare subsidy for low-income domestic households.
     * Criteria: Domestic category AND consumption <= 100 units.
     */
    public double calculateGovernmentSubsidy(int units, char categoryCode) {
        boolean isDomestic = (categoryCode == 'D' || categoryCode == 'd');
        // TOPIC 11 & 12 & 17
        boolean isSubsidyEligible = isDomestic && (units <= SUBSIDY_UNIT_THRESHOLD);
        return isSubsidyEligible ? GOVERNMENT_SUBSIDY : 0.0;
    }

    // =========================================================================
    // TOPIC 17: CHECK CUSTOMER CATEGORY BASED ON CONSUMPTION
    // Uses nested Ternary Operator (? :)
    // =========================================================================
    /**
     * Evaluates consumption level string label based on units consumed and tariff type.
     */
    public String evaluateCustomerCategoryLabel(int units, char categoryCode) {
        boolean isDomestic = (categoryCode == 'D' || categoryCode == 'd');

        // TOPIC 17: Nested Ternary Operators with Relational Operators
        if (isDomestic) {
            return (units <= 100) ? "Domestic: Lifeline Consumer (Subsidy Eligible)" :
                   (units <= 200) ? "Domestic: Standard Low Consumer" :
                   (units <= 300) ? "Domestic: Standard Medium Consumer" :
                                    "Domestic: High Consumption Consumer";
        } else {
            return (units <= 300) ? "Commercial: Small Enterprise" :
                                    "Commercial: Heavy Commercial Consumer";
        }
    }

    // =========================================================================
    // TOPIC 5: IMPLICIT AND EXPLICIT TYPE CASTING DEMONSTRATIONS
    // =========================================================================
    public void demonstrateTypeCasting(double finalPayableAmount, int units) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("     TOPIC 5: TYPE CASTING (IMPLICIT & EXPLICIT) DEMO       ");
        System.out.println("------------------------------------------------------------");

        // 1. Implicit Type Casting (Widening Conversion: no data loss)
        // int -> long -> float -> double
        int integerUnits = units;
        double implicitDoubleUnits = integerUnits; // int automatically widened to double
        System.out.println("1. Implicit Casting (Widening):");
        System.out.println("   int units (" + integerUnits + ") -> double: " + implicitDoubleUnits);

        byte smallPhase = 1;
        int widenedPhase = smallPhase; // byte automatically widened to int
        System.out.println("   byte phase (" + smallPhase + ") -> int: " + widenedPhase);

        // 2. Explicit Type Casting (Narrowing Conversion: requires cast operator)
        // double -> int (fractional part is truncated)
        int roundedBillInteger = (int) finalPayableAmount;
        System.out.println("\n2. Explicit Casting (Narrowing):");
        System.out.println("   double final bill (" + finalPayableAmount + ") -> (int): " + roundedBillInteger);

        // Calculating Green Loyalty Points: 1 point for every $10 billed
        int loyaltyPoints = (int) (finalPayableAmount / 10.0);
        System.out.println("   Calculated Loyalty Reward Points (int): " + loyaltyPoints);

        // Narrowing int units to short
        short shortUnitsRepresentation = (short) units;
        System.out.println("   int units (" + units + ") explicitly cast to short: " + shortUnitsRepresentation);
        System.out.println("------------------------------------------------------------");
    }

    // =========================================================================
    // TOPIC 13 & 14: ASSIGNMENT & UNARY OPERATORS DEMONSTRATION
    // Shows =, +=, -=, *=, /=, %= and ++, --, +, -, !, ~
    // =========================================================================
    public void demonstrateAssignmentAndUnaryOperators() {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("   TOPIC 13 & 14: ASSIGNMENT & UNARY OPERATORS DEMO         ");
        System.out.println("------------------------------------------------------------");

        // TOPIC 13: Assignment Operators
        double runningTotal = 100.0;
        System.out.println("Initial Value                    : " + runningTotal);

        runningTotal += 50.0;  // runningTotal = runningTotal + 50.0
        System.out.println("After Addition Assignment (+= 50): " + runningTotal);

        runningTotal -= 20.0;  // runningTotal = runningTotal - 20.0
        System.out.println("After Subtraction Assignment (-=20): " + runningTotal);

        runningTotal *= 1.10;  // 10% surcharge
        System.out.println("After Multiplicative Assignment (*=1.10): " + runningTotal);

        runningTotal /= 2.0;   // Split into two installments
        System.out.println("After Division Assignment (/= 2.0): " + runningTotal);

        int sampleNumber = 47;
        sampleNumber %= 10;    // Modulo assignment (find remainder)
        System.out.println("After Modulus Assignment (47 %= 10): " + sampleNumber);

        // TOPIC 14: Unary Operators
        System.out.println("\nUnary Operators Demonstration:");
        int counter = 10;
        System.out.println("Initial counter = " + counter);
        System.out.println("Postfix increment (counter++) = " + (counter++)); // prints 10, then counter becomes 11
        System.out.println("After postfix increment, counter = " + counter);
        System.out.println("Prefix increment (++counter) = " + (++counter));  // increments to 12, then prints 12
        System.out.println("Postfix decrement (counter--) = " + (counter--)); // prints 12, then counter becomes 11
        System.out.println("Prefix decrement (--counter) = " + (--counter));  // decrements to 10, then prints 10

        int positiveVal = +25;  // Unary plus
        int negativeVal = -positiveVal; // Unary minus
        System.out.println("Unary Plus (+25) = " + positiveVal + ", Unary Minus (-25) = " + negativeVal);

        boolean flag = true;
        System.out.println("Logical Complement (!true) = " + (!flag));

        int bitValue = 5; // Binary 00000101
        System.out.println("Bitwise Complement (~5) = " + (~bitValue)); // Inverts bits to -6
        System.out.println("------------------------------------------------------------");
    }

    // =========================================================================
    // TOPIC 15 & 16: BITWISE & SHIFT OPERATORS DEMONSTRATION
    // Shows &, |, ^, ~, <<, >>, >>> with Real Smart Meter Diagnostics
    // =========================================================================
    public void demonstrateBitwiseAndShiftOperators(int meterStatusFlags, int units) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("   TOPIC 15 & 16: BITWISE & SHIFT OPERATORS (SMART METER)   ");
        System.out.println("------------------------------------------------------------");

        // TOPIC 15: Bitwise Operators
        // 1. Bitwise AND (&): Test if specific status bit is set
        boolean isOnline = (meterStatusFlags & FLAG_METER_ONLINE) != 0;
        boolean hasAutoPay = (meterStatusFlags & FLAG_AUTO_PAY) != 0;
        boolean hasSolarExport = (meterStatusFlags & FLAG_SOLAR_EXPORT) != 0;
        boolean hasOffPeak = (meterStatusFlags & FLAG_OFF_PEAK_SAVER) != 0;

        System.out.println("Current Meter Flag Mask (int)    : " + meterStatusFlags + " (Binary: " + Integer.toBinaryString(meterStatusFlags) + ")");
        System.out.println("Bitwise AND (&) Diagnostic Tests:");
        System.out.println(" - Meter Online Status (& 1)     : " + (isOnline ? "ONLINE" : "OFFLINE"));
        System.out.println(" - Auto-Pay Enrolled   (& 2)     : " + (hasAutoPay ? "YES" : "NO"));
        System.out.println(" - Solar Grid Export   (& 4)     : " + (hasSolarExport ? "ACTIVE" : "INACTIVE"));
        System.out.println(" - Off-Peak Saver Plan (& 8)     : " + (hasOffPeak ? "ACTIVE" : "INACTIVE"));

        // 2. Bitwise OR (|): Combine flags into a configuration mask
        int combinedConfig = FLAG_METER_ONLINE | FLAG_AUTO_PAY | FLAG_SOLAR_EXPORT;
        System.out.println("\nBitwise OR (|) Combination:");
        System.out.println(" Combined Flags (1 | 2 | 4)      : " + combinedConfig + " (Binary: " + Integer.toBinaryString(combinedConfig) + ")");

        // 3. Bitwise XOR (^): Toggle a feature flag (e.g., toggle Solar Export)
        int toggledStatus = meterStatusFlags ^ FLAG_SOLAR_EXPORT;
        System.out.println("\nBitwise XOR (^) Toggle Test:");
        System.out.println(" Original Flags                  : " + meterStatusFlags);
        System.out.println(" After Toggling Solar Flag (^)   : " + toggledStatus);

        // 4. Bitwise NOT (~): Invert all bits
        int invertedMask = ~FLAG_METER_ONLINE;
        System.out.println("\nBitwise NOT (~) Inversion:");
        System.out.println(" Inverted FLAG_METER_ONLINE (~1) : " + invertedMask);

        // TOPIC 16: Shift Operators
        System.out.println("\nShift Operators Demonstration:");
        // Left Shift (<<): Multiplies by 2^n
        int basePriority = 1;
        int highPriorityShift = basePriority << 3; // 1 * 2^3 = 8
        System.out.println(" Left Shift (1 << 3) [Multiply 2^3] : " + highPriorityShift);

        // Signed Right Shift (>>): Divides by 2^n preserving sign
        int halfConsumptionEstimate = units >> 1; // units / 2^1
        System.out.println(" Signed Right Shift (" + units + " >> 1) [Fast Divide by 2] : " + halfConsumptionEstimate + " kWh");

        // Unsigned Right Shift (>>>): Fills top bits with zero regardless of sign
        int negativeToken = -16;
        int unsignedShiftResult = negativeToken >>> 2;
        System.out.println(" Unsigned Right Shift (-16 >>> 2)    : " + unsignedShiftResult);
        System.out.println("------------------------------------------------------------");
    }

    // =========================================================================
    // TOPIC 18: OPERATOR PRECEDENCE AND ASSOCIATIVITY DEMONSTRATION
    // Shows how Java evaluates expressions according to precedence rules
    // =========================================================================
    public void demonstrateOperatorPrecedence() {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("   TOPIC 18: OPERATOR PRECEDENCE & ASSOCIATIVITY DEMO       ");
        System.out.println("------------------------------------------------------------");

        // In Java:
        // Multiplicative operators (*, /, %) have higher precedence than Additive (+, -)
        // Relational operators (<, >, <=, >=) have higher precedence than Equality (==, !=)
        // Equality has higher precedence than Logical AND (&&), which is higher than Logical OR (||)
        // Ternary (? :) evaluated right before Assignment (=, +=)
        // Associativity is Left-to-Right for arithmetic/logical; Right-to-Left for assignment/ternary.

        double a = 100.0;
        double b = 20.0;
        double c = 5.0;

        // Without parentheses: b * c is evaluated first, then added to a
        double resultWithoutParens = a + b * c; // 100 + (20 * 5) = 100 + 100 = 200.0
        // With parentheses: (a + b) is evaluated first, then multiplied by c
        double resultWithParens = (a + b) * c;    // (100 + 20) * 5 = 120 * 5 = 600.0

        System.out.println("Formula 1: a + b * c  (Multiplication before Addition)");
        System.out.println("   100.0 + 20.0 * 5.0            = " + resultWithoutParens);
        System.out.println("Formula 2: (a + b) * c (Parentheses override Precedence)");
        System.out.println("   (100.0 + 20.0) * 5.0          = " + resultWithParens);

        // Complex billing expression demonstration:
        // finalAmount = base + fixed + fuel - discount
        double sampleBase = 500.0;
        double sampleFixed = 50.0;
        double fuelPercent = 0.05;
        double discountVal = 25.0;

        // Precedence breakdown:
        // 1. (sampleBase * fuelPercent) is evaluated first (Multiplicative)
        // 2. sampleBase + sampleFixed is evaluated next (Additive, left-to-right)
        // 3. result is added to fuel surcharge (Additive)
        // 4. discountVal is subtracted (Additive)
        double billEvaluation = sampleBase + sampleFixed + sampleBase * fuelPercent - discountVal;
        System.out.println("Complex Expression: base + fixed + base * fuelRate - discount");
        System.out.println("   500.0 + 50.0 + 500.0 * 0.05 - 25.0 = " + billEvaluation);

        // Associativity Demonstration (Right-to-Left for Assignment):
        int x, y, z;
        x = y = z = 40; // z is assigned 40, then y gets 40, then x gets 40
        System.out.println("Right-to-Left Assignment Associativity (x = y = z = 40): x=" + x + ", y=" + y + ", z=" + z);
        System.out.println("------------------------------------------------------------");
    }
}

