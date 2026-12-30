
public class JavaMethodsAssignment {

    // ================= STEP 1 =================
    // STATIC BLOCKS AND NON-STATIC BLOCKS

    // 1. Student Details
    static class Student {

        static void displayCollege() {
            System.out.println("College: Guru Nanak Institutions");
        }

        static {
            System.out.println("Student Static Block");
            displayCollege();
        }
    }

    // 2. Employee Details
    static class Employee {

        void displayEmployee() {
            System.out.println("Employee Name: Jyothi");
            System.out.println("Employee ID: 101");
            System.out.println("Salary: 30000");
        }

        {
            System.out.println("Employee Non-Static Block");
            displayEmployee();
        }
    }

    // 3. Product Details
    static class Product {

        static void displayProduct() {
            System.out.println("Product: Laptop");
            System.out.println("Price: 50000");
        }

        {
            System.out.println("Product Non-Static Block");
            displayProduct();
        }
    }

    // 4. Static and Non-Static Method Execution
    static class Demo {

        static void staticMethod() {
            System.out.println("Static Method");
        }

        void nonStaticMethod() {
            System.out.println("Non-Static Method");
        }

        static {
            System.out.println("Demo Static Block");
            staticMethod();
        }

        {
            System.out.println("Demo Non-Static Block");
            staticMethod();
            nonStaticMethod();
        }
    }

    // 5. Calling Non-Static Method from Static Block
    static class Test {

        static void staticMethod() {
            System.out.println("Test Static Method");
        }

        void nonStaticMethod() {
            System.out.println("Test Non-Static Method");
        }

        static {
            System.out.println("Test Static Block");
            staticMethod();

            // nonStaticMethod(); // Compilation Error

            Test t = new Test();
            t.nonStaticMethod();
        }
    }

    // ================= STEP 2 =================
    // VOID METHODS WITH ARGUMENTS

    // 1. Calculate Total Travel Expenses
    static void calculateTravelExpenses(
            int busFare, int foodExpenses, int hotelCharges) {

        int total = busFare + foodExpenses + hotelCharges;

        System.out.println("Total Travel Expenses: " + total);
    }

    // 2. Calculate Employee Annual Salary
    static void calculateAnnualSalary(int monthlySalary) {

        int annualSalary = monthlySalary * 12;

        System.out.println("Annual Salary: " + annualSalary);
    }

    // 3. Calculate Total Bill
    static void calculateBill(int price, int quantity) {

        int total = price * quantity;

        System.out.println("Total Bill: " + total);
    }

    // 4. Calculate Simple Interest
    static void calculateInterest(int p, int t, int r) {

        int interest = (p * t * r) / 100;

        System.out.println("Simple Interest: " + interest);
    }

    // 5. Calculate Area of Rectangle
    static void calculateArea(int length, int breadth) {

        int area = length * breadth;

        System.out.println("Area of Rectangle: " + area);
    }

    // 6. Calculate Total Marks
    static void calculateTotal(
            int m1, int m2, int m3, int m4, int m5) {

        int total = m1 + m2 + m3 + m4 + m5;

        System.out.println("Total Marks: " + total);
    }

    // 7. Swap Two Numbers
    static void swap(int a, int b) {

        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    // ================= STEP 3 =================
    // RETURN TYPE METHODS WITH ARGUMENTS

    // 1. Calculate Total Distance
    static int calculateDistance(int speed, int time) {

        return speed * time;
    }

    // 2. Calculate Final Price After Discount
    static double calculateFinalPrice(double price, double discount) {

        return price - (price * discount / 100);
    }

    // 3. Calculate Total Monthly Rent
    static int calculateRent(int rentPerDay, int numberOfDays) {

        return rentPerDay * numberOfDays;
    }

    // 4. Calculate Fuel Cost
    static double calculateFuelCost(double fuelPrice, double litres) {

        return fuelPrice * litres;
    }

    // 5. Calculate Total Working Hours
    static int calculateWorkingHours(int days, int hoursPerDay) {

        return days * hoursPerDay;
    }

    // 6. Calculate Internet Bill
    static int calculateInternetBill(
            int monthlyCharge, int extraUsageCharge) {

        return monthlyCharge + extraUsageCharge;
    }

    // 7. Calculate Printing Cost
    static int calculatePrintingCost(
            int costPerPage, int numberOfPages) {

        return costPerPage * numberOfPages;
    }

    // 8. Calculate Area of Triangle
    static double calculateTriangleArea(double base, double height) {

        return (base * height) / 2;
    }

    // 9. Calculate Perimeter of Square
    static int calculateSquarePerimeter(int side) {

        return 4 * side;
    }

    // 10. Convert Hours into Minutes
    static int convertToMinutes(int hours) {

        return hours * 60;
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        System.out.println("===== STEP 1 =====");

        System.out.println("Student Details:");
        new Student();

        System.out.println("\nEmployee Details:");
        new Employee();

        System.out.println("\nProduct Details:");
        new Product();

        System.out.println("\nDemo Execution:");
        new Demo();

        System.out.println("\nTest Execution:");
        new Test();

        System.out.println("\n===== STEP 2 =====");

        calculateTravelExpenses(500, 1000, 2000);

        calculateAnnualSalary(30000);

        calculateBill(100, 5);

        calculateInterest(10000, 2, 5);

        calculateArea(10, 5);

        calculateTotal(90, 80, 70, 85, 95);

        swap(10, 20);

        System.out.println("\n===== STEP 3 =====");

        System.out.println("Total Distance: "
                + calculateDistance(60, 2));

        System.out.println("Final Price: "
                + calculateFinalPrice(1000, 10));

        System.out.println("Total Rent: "
                + calculateRent(500, 30));

        System.out.println("Fuel Cost: "
                + calculateFuelCost(105.5, 10));

        System.out.println("Working Hours: "
                + calculateWorkingHours(25, 8));

        System.out.println("Internet Bill: "
                + calculateInternetBill(500, 100));

        System.out.println("Printing Cost: "
                + calculatePrintingCost(5, 100));

        System.out.println("Triangle Area: "
                + calculateTriangleArea(10, 6));

        System.out.println("Square Perimeter: "
                + calculateSquarePerimeter(5));

        System.out.println("Minutes: "
                + convertToMinutes(2));
    }
}
