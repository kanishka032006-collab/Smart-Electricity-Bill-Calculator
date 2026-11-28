/**
 * Project Name: Smart Electricity Bill Calculator
 * File: Customer.java
 * 
 * Module 1 Concepts Demonstrated:
 * - Topic 1: Variables and Constants (final, static final)
 * - Topic 2: Variable Declaration, Initialization and Assignment
 * - Topic 3: Primitive Data Types (byte, short, int, long, float, double, char, boolean)
 * - Topic 4: Non-Primitive Data Types (String, Arrays)
 * - Topic 5: Implicit and Explicit Type Casting
 * - Topic 6: Local, Instance and Static Variables
 * - Topic 7: final Keyword
 * - Topic 8: Variable Scope and Lifetime (Class, Instance, Method, Block Scope)
 * - Topic 9: Naming Conventions (PascalCase, camelCase, UPPER_SNAKE_CASE)
 * - Topic 14: Unary Operators (++, --)
 */

public class Customer {

    // =========================================================================
    // TOPIC 1 & 7: CONSTANTS (static final) & TOPIC 9: NAMING CONVENTIONS
    // Constants use UPPER_SNAKE_CASE naming convention
    // =========================================================================
    public static final String UTILITY_PROVIDER = "Smart Power Corporation Ltd.";
    public static final String REGION_CODE = "NORTH-ZONE-01";

    // =========================================================================
    // TOPIC 6: STATIC VARIABLE (Class-level variable shared by all instances)
    // Maintained to track the total number of customers created/processed
    // =========================================================================
    public static int totalCustomers = 0;

    // =========================================================================
    // TOPIC 3: PRIMITIVE DATA TYPES & TOPIC 6: INSTANCE VARIABLES
    // Every primitive type in Java is used meaningfully here:
    // 1. byte    - connectionPhase (1 for Single Phase, 3 for Three Phase)
    // 2. short   - billingCycleDays (number of days in the billing cycle, e.g., 30)
    // 3. int     - customerId, unitsConsumed (standard whole numbers)
    // 4. long    - meterSerialNumber (large 12-digit digital meter serial number)
    // 5. float   - fuelSurchargeRate (fractional surcharge rate, e.g., 0.05f)
    // 6. double  - previousBalance (precise monetary value)
    // 7. char    - categoryCode ('D' for Domestic, 'C' for Commercial)
    // 8. boolean - isAutoPayEnabled (flag indicating automatic payment status)
    // =========================================================================
    private int customerId;                 // Topic 3: int primitive
    private String customerName;            // Topic 4: Non-Primitive String
    private char categoryCode;              // Topic 3: char primitive ('D' or 'C')
    private byte connectionPhase;           // Topic 3: byte primitive (1 or 3)
    private short billingCycleDays;         // Topic 3: short primitive (typically 30)
    private int unitsConsumed;              // Topic 3: int primitive
    private long meterSerialNumber;         // Topic 3: long primitive (e.g., 987654321098L)
    private float fuelSurchargeRate;        // Topic 3: float primitive (e.g., 0.05f)
    private double previousBalance;         // Topic 3: double primitive
    private boolean isAutoPayEnabled;       // Topic 3: boolean primitive
    private int meterStatusFlags;           // Topic 15: Bitwise status flags mask

    // =========================================================================
    // TOPIC 4: NON-PRIMITIVE DATA TYPE - ARRAYS
    // Stores past meter readings for the last 3 billing cycles
    // =========================================================================
    private int[] pastConsumptionHistory;

    // =========================================================================
    // TOPIC 2: CONSTRUCTORS - DECLARATION, INITIALIZATION & ASSIGNMENT
    // =========================================================================

    /**
     * Default Constructor
     * Demonstrates explicit variable initialization with default values
     */
    public Customer() {
        // Topic 2: Variable Assignment
        this.customerId = 1000;
        this.customerName = "Default Consumer";
        this.categoryCode = 'D';
        this.connectionPhase = 1;
        this.billingCycleDays = 30;
        this.unitsConsumed = 0;
        this.meterSerialNumber = 100000000001L; // Topic 3: long literal with 'L' suffix
        this.fuelSurchargeRate = 0.05f;         // Topic 3: float literal with 'f' suffix
        this.previousBalance = 0.0;
        this.isAutoPayEnabled = false;
        this.meterStatusFlags = 1;               // Active by default
        this.pastConsumptionHistory = new int[]{0, 0, 0};

        // Topic 14: Unary Operator (++) to increment static customer count
        totalCustomers++;
    }

    /**
     * Parameterized Constructor
     * Demonstrates initializing instance variables from parameter values
     */
    public Customer(int customerId, String customerName, char categoryCode,
                    byte connectionPhase, short billingCycleDays, int unitsConsumed,
                    long meterSerialNumber, float fuelSurchargeRate, double previousBalance,
                    boolean isAutoPayEnabled, int meterStatusFlags, int[] pastConsumptionHistory) {

        // Topic 2: Assignment of parameters to instance variables
        this.customerId = customerId;
        this.customerName = customerName;
        this.categoryCode = categoryCode;
        this.connectionPhase = connectionPhase;
        this.billingCycleDays = billingCycleDays;
        this.unitsConsumed = unitsConsumed;
        this.meterSerialNumber = meterSerialNumber;
        this.fuelSurchargeRate = fuelSurchargeRate;
        this.previousBalance = previousBalance;
        this.isAutoPayEnabled = isAutoPayEnabled;
        this.meterStatusFlags = meterStatusFlags;
        this.pastConsumptionHistory = pastConsumptionHistory;

        // Topic 14: Postfix Increment Unary Operator (totalCustomers++)
        totalCustomers++;
    }

    // =========================================================================
    // TOPIC 8: VARIABLE SCOPE AND LIFETIME DEMONSTRATION METHOD
    // Shows Class scope, Instance scope, Method local scope, and Block scope
    // =========================================================================
    public void demonstrateVariableScope() {
        // TOPIC 6 & 8: Local Variable (Method Scope)
        // Lifetime: Created when demonstrateVariableScope() is called, destroyed on method return.
        int methodScopeVariable = 100;
        System.out.println("   [Scope Demo] Local variable (Method Scope) = " + methodScopeVariable);

        // Nested Block Scope
        {
            // Block Scope Variable: visible ONLY within these curly braces
            int blockScopeVariable = 50;
            System.out.println("   [Scope Demo] Nested Block Scope variable = " + blockScopeVariable);
            System.out.println("   [Scope Demo] Accessing method scope inside block = " + (methodScopeVariable + blockScopeVariable));
        }
        // blockScopeVariable cannot be accessed here; attempting to do so would cause a compile error.
        System.out.println("   [Scope Demo] Exited block scope. methodScopeVariable is still alive = " + methodScopeVariable);
    }

    // =========================================================================
    // GETTER AND SETTER METHODS (Topic 9: camelCase naming convention)
    // =========================================================================

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public char getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(char categoryCode) {
        this.categoryCode = categoryCode;
    }

    public byte getConnectionPhase() {
        return connectionPhase;
    }

    public void setConnectionPhase(byte connectionPhase) {
        this.connectionPhase = connectionPhase;
    }

    public short getBillingCycleDays() {
        return billingCycleDays;
    }

    public void setBillingCycleDays(short billingCycleDays) {
        this.billingCycleDays = billingCycleDays;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    public long getMeterSerialNumber() {
        return meterSerialNumber;
    }

    public void setMeterSerialNumber(long meterSerialNumber) {
        this.meterSerialNumber = meterSerialNumber;
    }

    public float getFuelSurchargeRate() {
        return fuelSurchargeRate;
    }

    public void setFuelSurchargeRate(float fuelSurchargeRate) {
        this.fuelSurchargeRate = fuelSurchargeRate;
    }

    public double getPreviousBalance() {
        return previousBalance;
    }

    public void setPreviousBalance(double previousBalance) {
        this.previousBalance = previousBalance;
    }

    public boolean isAutoPayEnabled() {
        return isAutoPayEnabled;
    }

    public void setAutoPayEnabled(boolean autoPayEnabled) {
        isAutoPayEnabled = autoPayEnabled;
    }

    public int getMeterStatusFlags() {
        return meterStatusFlags;
    }

    public void setMeterStatusFlags(int meterStatusFlags) {
        this.meterStatusFlags = meterStatusFlags;
    }

    public int[] getPastConsumptionHistory() {
        return pastConsumptionHistory;
    }

    public void setPastConsumptionHistory(int[] pastConsumptionHistory) {
        this.pastConsumptionHistory = pastConsumptionHistory;
    }

    // =========================================================================
    // DISPLAY CUSTOMER DETAILS
    // =========================================================================
    public void displayCustomerSummary() {
        System.out.println("------------------------------------------------------------");
        System.out.println("              CUSTOMER PROFILE & METER DETAILS              ");
        System.out.println("------------------------------------------------------------");
        System.out.println("Utility Provider       : " + UTILITY_PROVIDER);
        System.out.println("Customer ID            : " + customerId);
        System.out.println("Customer Name          : " + customerName);
        System.out.println("Tariff Category        : " + (categoryCode == 'D' || categoryCode == 'd' ? "Domestic" : "Commercial"));
        System.out.println("Connection Type        : " + connectionPhase + "-Phase AC Connection");
        System.out.println("Meter Serial Number    : " + meterSerialNumber);
        System.out.println("Billing Cycle Duration : " + billingCycleDays + " Days");
        System.out.println("Auto-Pay Status        : " + (isAutoPayEnabled ? "Enabled (Eligible for Rebate)" : "Disabled"));
        System.out.println("Units Consumed         : " + unitsConsumed + " kWh");
        System.out.println("Past 3 Months History  : [" + pastConsumptionHistory[0] + " kWh, " 
                                                    + pastConsumptionHistory[1] + " kWh, " 
                                                    + pastConsumptionHistory[2] + " kWh]");
        System.out.println("Total Registered Users : " + totalCustomers);
        System.out.println("------------------------------------------------------------");
    }
}

