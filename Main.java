/**
 * Project Name: Smart Electricity Bill Calculator
 * File: Main.java
 * 
 * Module 1 Concepts Demonstrated:
 * - Topic 1: Variables and Constants
 * - Topic 2: Variable Declaration, Initialization and Assignment
 * - Topic 3: Primitive Data Types (byte, short, int, long, float, double, char, boolean)
 * - Topic 4: Non-Primitive Data Types (String, Arrays)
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

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // TOPIC 6 & 8: Local variable (Method Scope of main)
        Scanner scanner = new Scanner(System.in);
        BillCalculator calculator = new BillCalculator();

        System.out.println("============================================================");
        System.out.println("     WELCOME TO SMART ELECTRICITY BILL CALCULATOR SYSTEM    ");
        System.out.println("                " + Customer.UTILITY_PROVIDER + "               ");
        System.out.println("============================================================");
        System.out.println("This system demonstrates Core Java Module 1 Concepts:");
        System.out.println("- Variables, Constants, Primitives, Non-Primitives (Arrays/Strings)");
        System.out.println("- Type Casting (Implicit/Explicit), Scope, Lifetime, Static Variables");
        System.out.println("- Arithmetic, Relational, Logical, Assignment, Unary Operators");
        System.out.println("- Bitwise, Shift, Ternary Operators & Operator Precedence");
        System.out.println("============================================================\n");

        System.out.println("Select Mode:");
        System.out.println("1. Interactive Mode (Enter your own customer data)");
        System.out.println("2. Automated Demonstration Mode (Run comprehensive test cases)");
        System.out.print("Enter choice (1 or 2, default is 2): ");

        String choiceInput = "";
        if (scanner.hasNextLine()) {
            choiceInput = scanner.nextLine().trim();
        }

        // TOPIC 11 & 12: Relational and Logical Operators
        if (choiceInput.equals("1")) {
            runInteractiveSession(scanner, calculator);
        } else {
            runAutomatedDemonstration(calculator);
        }

        System.out.println("\n============================================================");
        System.out.println("           APPLICATION EXECUTION COMPLETED SUCCESSFULLY      ");
        System.out.println("     Total Registered Customers in System: " + Customer.totalCustomers);
        System.out.println("============================================================");
        scanner.close();
    }

    /**
     * Interactive Session: Collects user details from console and generates bill.
     */
    private static void runInteractiveSession(Scanner scanner, BillCalculator calculator) {
        System.out.println("\n--- [INTERACTIVE MODE: CUSTOMER REGISTRATION & BILLING] ---");

        // TOPIC 2: Variable Declaration
        int id;
        String name;
        char category;
        byte phase;
        int units;
        boolean autoPay;
        boolean solarConnected;

        try {
            System.out.print("Enter Customer ID (e.g. 1001): ");
            id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Customer Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                name = "Consumer";
            }

            System.out.print("Enter Category ['D' for Domestic, 'C' for Commercial]: ");
            String catStr = scanner.nextLine().trim().toUpperCase();
            category = (!catStr.isEmpty()) ? catStr.charAt(0) : 'D';

            System.out.print("Enter Connection Phase [1 for Single-Phase, 3 for Three-Phase]: ");
            phase = Byte.parseByte(scanner.nextLine().trim());

            System.out.print("Enter Electricity Units Consumed in kWh (e.g. 175): ");
            units = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enable Auto-Pay Discount Rebate? [Y/N]: ");
            String autoPayStr = scanner.nextLine().trim().toUpperCase();
            autoPay = autoPayStr.startsWith("Y");

            System.out.print("Is Rooftop Solar Net-Metering Connected? [Y/N]: ");
            String solarStr = scanner.nextLine().trim().toUpperCase();
            solarConnected = solarStr.startsWith("Y");

        } catch (Exception e) {
            System.out.println("[Notice] Invalid or partial input. Falling back to default demo values.");
            id = 1001;
            name = "Ramesh Kumar";
            category = 'D';
            phase = 1;
            units = 185;
            autoPay = true;
            solarConnected = false;
        }

        // TOPIC 15: Bitwise flag construction
        int meterFlags = BillCalculator.FLAG_METER_ONLINE;
        if (autoPay) {
            meterFlags |= BillCalculator.FLAG_AUTO_PAY;
        }
        if (solarConnected) {
            meterFlags |= BillCalculator.FLAG_SOLAR_EXPORT;
        }

        // TOPIC 3 & 4: Data types
        short cycleDays = 30;
        long meterNumber = 987654321011L;
        float fuelRate = 0.05f;
        double openingBalance = 0.0;
        int[] pastReadings = {140, 160, units};

        // TOPIC 2 & 6: Create Customer instance
        Customer customer = new Customer(id, name, category, phase, cycleDays, units,
                meterNumber, fuelRate, openingBalance, autoPay, meterFlags, pastReadings);

        // Generate and Print Bill
        generateAndPrintInvoice(customer, calculator);

        // Run Concept Demonstrations
        runConceptDemonstrations(customer, calculator);
    }

    /**
     * Automated Demonstration Mode: Runs two comprehensive scenarios (Domestic and Commercial)
     * and shows all 18 Module 1 concepts in action.
     */
    private static void runAutomatedDemonstration(BillCalculator calculator) {
        System.out.println("\n--- [AUTOMATED DEMONSTRATION MODE] ---");
        System.out.println("Processing sample scenarios to demonstrate all functional requirements.\n");

        // =====================================================================
        // CASE 1: DOMESTIC CONSUMER (Subsidized & Auto-Pay Discount Eligible)
        // =====================================================================
        System.out.println(">>> SCENARIO 1: DOMESTIC HOUSEHOLD CONSUMER");
        int[] pastHistory1 = {85, 92, 98};
        int flagsCust1 = BillCalculator.FLAG_METER_ONLINE | BillCalculator.FLAG_AUTO_PAY; // Active + AutoPay (1 | 2 = 3)

        Customer customer1 = new Customer(
            1001,                           // customerId (int)
            "Priya Sharma",                 // customerName (String)
            'D',                            // categoryCode (char)
            (byte) 1,                       // connectionPhase (byte)
            (short) 30,                     // billingCycleDays (short)
            95,                             // unitsConsumed (int) - Low consumption <= 100
            987654321012L,                  // meterSerialNumber (long)
            0.05f,                          // fuelSurchargeRate (float)
            0.0,                            // previousBalance (double)
            true,                           // isAutoPayEnabled (boolean)
            flagsCust1,                     // meterStatusFlags (int)
            pastHistory1                    // pastConsumptionHistory (int[])
        );

        generateAndPrintInvoice(customer1, calculator);

        // =====================================================================
        // CASE 2: COMMERCIAL ENTERPRISE CONSUMER (High Usage & Commercial Premium)
        // =====================================================================
        System.out.println("\n>>> SCENARIO 2: COMMERCIAL ENTERPRISE CONSUMER");
        int[] pastHistory2 = {320, 390, 440};
        // Flags: Online + Solar Net-Metering (1 | 4 = 5)
        int flagsCust2 = BillCalculator.FLAG_METER_ONLINE | BillCalculator.FLAG_SOLAR_EXPORT;

        Customer customer2 = new Customer(
            1002,                           // customerId (int)
            "Apex Tech Innovations Ltd.",   // customerName (String)
            'C',                            // categoryCode (char)
            (byte) 3,                       // connectionPhase (byte) - 3 Phase
            (short) 30,                     // billingCycleDays (short)
            440,                            // unitsConsumed (int) - High consumption
            987654322045L,                  // meterSerialNumber (long)
            0.05f,                          // fuelSurchargeRate (float)
            150.00,                         // previousBalance (double) - Has previous arrears
            false,                          // isAutoPayEnabled (boolean)
            flagsCust2,                     // meterStatusFlags (int)
            pastHistory2                    // pastConsumptionHistory (int[])
        );

        generateAndPrintInvoice(customer2, calculator);

        // Run in-depth concept demonstrations using customer 1
        runConceptDemonstrations(customer1, calculator);
    }

    /**
     * Generates and prints the final formatted electricity invoice.
     */
    private static void generateAndPrintInvoice(Customer customer, BillCalculator calculator) {
        int units = customer.getUnitsConsumed();
        char category = customer.getCategoryCode();

        // 1. Calculate Base Energy Charges across slabs
        // TOPIC 4: Array to store individual slab charges
        double[] slabBreakdown = new double[4];
        double baseEnergyCharge = calculator.calculateBaseEnergyCharge(units, slabBreakdown);

        // 2. Calculate Additional Charges
        double fixedCharge = BillCalculator.FIXED_METER_CHARGE;
        double fuelSurcharge = calculator.calculateFuelSurcharge(baseEnergyCharge, customer.getFuelSurchargeRate());
        double commercialSurcharge = calculator.calculateCommercialSurcharge(baseEnergyCharge, category);

        // TOPIC 10 & 18: Subtotal using arithmetic addition and operator precedence
        double subtotalBeforeTax = baseEnergyCharge + fixedCharge + fuelSurcharge + commercialSurcharge;
        double taxAmount = calculator.calculateTax(subtotalBeforeTax);

        // 3. Gross Total Bill
        double grossBill = subtotalBeforeTax + taxAmount;

        // 4. Discounts and Subsidies
        boolean isDiscountEligible = calculator.checkDiscountEligibility(units, category, customer.isAutoPayEnabled());
        double discountAmount = calculator.calculateDiscount(grossBill, isDiscountEligible);
        double subsidyAmount = calculator.calculateGovernmentSubsidy(units, category);

        // 5. Net Payable Calculation
        // TOPIC 10 & 18: Operator precedence with parentheses
        double netPayable = (grossBill - discountAmount - subsidyAmount) + customer.getPreviousBalance();

        // TOPIC 5: Explicit Type Casting for rounded amount & loyalty points
        int roundedPayableAmount = (int) Math.round(netPayable);
        int loyaltyPoints = (int) (netPayable / 10.0); // 1 point for every $10 billed

        // Consumption category description (Topic 17: Ternary operator)
        String categoryDescription = calculator.evaluateCustomerCategoryLabel(units, category);

        // TOPIC 10: Arithmetic Division for daily average consumption
        // Implicit casting of billingCycleDays to double
        double dailyAverageConsumption = (double) units / customer.getBillingCycleDays();

        // =====================================================================
        // DISPLAY FORMATTED ELECTRICITY INVOICE
        // =====================================================================
        System.out.println("======================================================================");
        System.out.println("                 SMART ELECTRICITY BILLING INVOICE                    ");
        System.out.println("                   " + Customer.UTILITY_PROVIDER);
        System.out.println("======================================================================");
        System.out.printf("Bill Reference No      : BILL-2026-%04d%n", customer.getCustomerId());
        System.out.printf("Customer ID            : %d%n", customer.getCustomerId());
        System.out.printf("Customer Name          : %s%n", customer.getCustomerName());
        System.out.printf("Tariff Category        : %s (Code: '%c')%n", 
                (category == 'D' || category == 'd' ? "Domestic" : "Commercial"), category);
        System.out.printf("Connection Type        : %d-Phase AC Connection%n", customer.getConnectionPhase());
        System.out.printf("Meter Serial Number    : %d%n", customer.getMeterSerialNumber());
        System.out.printf("Consumption Category   : %s%n", categoryDescription);
        System.out.printf("Billing Cycle Period   : %d Days%n", customer.getBillingCycleDays());
        System.out.println("----------------------------------------------------------------------");
        System.out.println("                       CONSUMPTION BREAKDOWN                          ");
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Total Units Consumed   : %d kWh%n", units);
        System.out.printf("Daily Average Usage    : %.2f kWh/day%n", dailyAverageConsumption);
        System.out.printf("- %s: $ %7.2f%n", BillCalculator.SLAB_DESCRIPTIONS[0], slabBreakdown[0]);
        System.out.printf("- %s: $ %7.2f%n", BillCalculator.SLAB_DESCRIPTIONS[1], slabBreakdown[1]);
        System.out.printf("- %s: $ %7.2f%n", BillCalculator.SLAB_DESCRIPTIONS[2], slabBreakdown[2]);
        System.out.printf("- %s: $ %7.2f%n", BillCalculator.SLAB_DESCRIPTIONS[3], slabBreakdown[3]);
        System.out.println("----------------------------------------------------------------------");
        System.out.println("                          CHARGES BREAKDOWN                           ");
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Total Base Energy Charges     : $ %8.2f%n", baseEnergyCharge);
        System.out.printf("Fixed Meter Service Charge    : $ %8.2f%n", fixedCharge);
        System.out.printf("Fuel Surcharge Adjustment     : $ %8.2f (at %.1f%%)%n", fuelSurcharge, (customer.getFuelSurchargeRate() * 100));
        System.out.printf("Commercial Tariff Premium     : $ %8.2f%n", commercialSurcharge);
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Subtotal (Energy + Fixed)     : $ %8.2f%n", subtotalBeforeTax);
        System.out.printf("Electricity Duty / Tax (8.0%%) : $ %8.2f%n", taxAmount);
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Gross Bill Amount             : $ %8.2f%n", grossBill);
        System.out.printf("Government Subsidy Rebate (-) : $ %8.2f%n", subsidyAmount);
        System.out.printf("Auto-Pay / Prompt Discount (-) : $ %8.2f (Eligible: %b)%n", discountAmount, isDiscountEligible);
        System.out.printf("Previous Outstanding Balance  : $ %8.2f%n", customer.getPreviousBalance());
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("TOTAL NET PAYABLE AMOUNT      : $ %8.2f%n", netPayable);
        System.out.printf("Rounded Integer Payable (Cast): $ %d%n", roundedPayableAmount);
        System.out.printf("Loyalty Reward Points Earned  : %d Points%n", loyaltyPoints);
        System.out.println("======================================================================\n");
    }

    /**
     * Executes individual demonstrations for Module 1 topics.
     */
    private static void runConceptDemonstrations(Customer customer, BillCalculator calculator) {
        System.out.println("\n============================================================");
        System.out.println("   MODULE 1 CONCEPTS IN-DEPTH DEMONSTRATION & VERIFICATION  ");
        System.out.println("============================================================");

        // Topic 5: Implicit & Explicit Type Casting
        calculator.demonstrateTypeCasting(285.75, customer.getUnitsConsumed());

        // Topic 8: Variable Scope and Lifetime
        System.out.println("\n------------------------------------------------------------");
        System.out.println("        TOPIC 8: VARIABLE SCOPE & LIFETIME DEMO             ");
        System.out.println("------------------------------------------------------------");
        customer.demonstrateVariableScope();
        System.out.println("------------------------------------------------------------");

        // Topic 13 & 14: Assignment and Unary Operators
        calculator.demonstrateAssignmentAndUnaryOperators();

        // Topic 15 & 16: Bitwise and Shift Operators
        calculator.demonstrateBitwiseAndShiftOperators(customer.getMeterStatusFlags(), customer.getUnitsConsumed());

        // Topic 18: Operator Precedence and Associativity
        calculator.demonstrateOperatorPrecedence();
    }
}

