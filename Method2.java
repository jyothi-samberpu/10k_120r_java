
class Student {

    static void displayCollege() {
        System.out.println("College: Guru Nanak Institutions");
    }

    static {
        System.out.println("Student Static Block");
        displayCollege();
    }
}

class Employee {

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

class Product {

    static void displayProduct() {
        System.out.println("Product Name: Laptop");
        System.out.println("Product Price: 50000");
    }

    {
        System.out.println("Product Non-Static Block");
        displayProduct();
    }
}

class Demo {

    static void staticMethod() {
        System.out.println("Static Method Executed");
    }

    void nonStaticMethod() {
        System.out.println("Non-Static Method Executed");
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

class Test {

    static void staticMethod() {
        System.out.println("Test Static Method");
    }

    void nonStaticMethod() {
        System.out.println("Test Non-Static Method");
    }

    static {
        System.out.println("Test Static Block");

        // Calling static method directly
        staticMethod();

        // Direct call causes compilation error:
        // nonStaticMethod();

        // Correct way: create an object
        Test t = new Test();
        t.nonStaticMethod();
    }
}

public class Methods2 {

    // STEP 2: VOID METHODS WITH ARGUMENTS

    static void calculateTravelExpenses(int busFare, int foodExpenses, int hotelCharges) {
        int total = busFare + foodExpenses + hotelCharges;
        System.out.println("Travel Expenses: " + total);
    }

    static void calculateAnnualSalary(int monthlySalary) {
        int annualSalary = monthlySalary * 12;
        System.out.println("Annual Salary: " + annualSalary);
    }

    static void calculateBill(int price, int quantity) {
        int total = price * quantity;
        System.out.println("Total Bill: " + total);
    }

    static void calculateInterest(int p, int t, int r) {
        int interest = (p * t * r) / 100;
        System.out.println("Simple Interest: " + interest);
    }

    static void calculateArea(int length, int breadth) {
        int area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }

    static void calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        int total = m1 + m2 + m3 + m4 + m5;
        System.out.println("Total Marks: " + total);
    }

    static void swap(int a, int b) {
        System.out.println("Before Swapping: a=" + a + ", b=" + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping: a=" + a + ", b=" + b);
    }

    // STEP 3: RETURN TYPE METHODS WITH ARGUMENTS

    static int calculateDistance(int speed, int time) {
        return speed * time;
    }

    static double calculateFinalPrice(double price, double discount) {
        return price - (price * discount / 100);
    }

    static int calculateRent(int rentPerDay, int numberOfDays) {
        return rentPerDay * numberOfDays;
    }

    static double calculateFuelCost(double fuelPrice, double litres) {
        return fuelPrice * litres;
    }

    static int calculateWorkingHours(int days, int hoursPerDay) {
        return days * hoursPerDay;
    }

    static int calculateInternetBill(int monthlyCharge, int extraUsageCharge) {
        return monthlyCharge + extraUsageCharge;
    }

    static int calculatePrintingCost(int costPerPage, int numberOfPages) {
        return costPerPage * numberOfPages;
    }

    static double calculateTriangleArea(double base, double height) {
        return (base * height) / 2;
    }

    static int calculateSquarePerimeter(int side) {
        return 4 * side;
    }

    static int convertToMinutes(int hours) {
        return hours * 60;
    }

    public static void main(String[] args) {

        System.out.println("===== STEP 1 =====");

        new Student();
        new Employee();
        new Product();
        new Demo();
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

        System.out.println("Distance: " + calculateDistance(60, 2));
        System.out.println("Final Price: " + calculateFinalPrice(1000, 10));
        System.out.println("Rent: " + calculateRent(500, 30));
        System.out.println("Fuel Cost: " + calculateFuelCost(105.5, 10));
        System.out.println("Working Hours: " + calculateWorkingHours(25, 8));
        System.out.println("Internet Bill: " + calculateInternetBill(500, 100));
        System.out.println("Printing Cost: " + calculatePrintingCost(5, 100));
        System.out.println("Triangle Area: " + calculateTriangleArea(10, 6));
        System.out.println("Square Perimeter: " + calculateSquarePerimeter(5));
        System.out.println("Minutes: " + convertToMinutes(2));
    }
}
