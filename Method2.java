
class Student {
    static void displayCollege() {
        System.out.println("College: Guru Nanak Institutions");
    }

    static {
        displayCollege();
    }
}

class Employee {
    void displayEmployee() {
        System.out.println("Employee: Jyothi");
        System.out.println("Employee ID: 101");
    }

    {
        displayEmployee();
    }
}

class Product {
    static void displayProduct() {
        System.out.println("Product: Laptop");
        System.out.println("Price: 50000");
    }

    {
        displayProduct();
    }
}

class Demo {
    static void staticMethod() {
        System.out.println("Static Method");
    }

    void nonStaticMethod() {
        System.out.println("Non-Static Method");
    }

    static {
        staticMethod();
    }

    {
        staticMethod();
        nonStaticMethod();
    }

    public static void main(String[] args) {
        Demo d = new Demo();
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
        staticMethod();

        // nonStaticMethod(); // Compilation error:
        // Non-static method cannot be called directly
        // inside a static block.
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.nonStaticMethod();
    }
}

public class Method2 {

    // STEP 2: VOID METHODS WITH ARGUMENTS

    static void calculateTravelExpenses(
            double transport, double food, double stay) {
        double total = transport + food + stay;
        System.out.println("Travel Expenses: " + total);
    }

    static void calculateAnnualSalary(double monthlySalary) {
        double annualSalary = monthlySalary * 12;
        System.out.println("Annual Salary: " + annualSalary);
    }

    static void calculateBill(int quantity, double price) {
        double bill = quantity * price;
        System.out.println("Bill Amount: " + bill);
    }

    static void calculateInterest(
            double principal, double rate, double time) {
        double interest = (principal * rate * time) / 100;
        System.out.println("Simple Interest: " + interest);
    }

    static void calculateArea(double length, double width) {
        double area = length * width;
        System.out.println("Rectangle Area: " + area);
    }

    static void calculateTotal(int a, int b, int c) {
        int total = a + b + c;
        System.out.println("Total: " + total);
    }

    static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    // STEP 3: RETURN TYPE METHODS WITH ARGUMENTS

    static double calculateDistance(double speed, double time) {
        return speed * time;
    }

    static double calculateFinalPrice(double price, double discount) {
        return price - (price * discount / 100);
    }

    static double calculateRent(double monthlyRent, int months) {
        return monthlyRent * months;
    }

    static double calculateFuelCost(double litres, double pricePerLitre) {
        return litres * pricePerLitre;
    }

    static double calculateWorkingHours(double start, double end) {
        return end - start;
    }

    static double calculateInternetBill(double dataUsed, double rate) {
        return dataUsed * rate;
    }

    static double calculatePrintingCost(int pages, double costPerPage) {
        return pages * costPerPage;
    }

    static double calculateTriangleArea(double base, double height) {
        return 0.5 * base * height;
    }

    static double calculateSquarePerimeter(double side) {
        return 4 * side;
    }

    static int convertToMinutes(int hours) {
        return hours * 60;
    }

    public static void main(String[] args) {

        // STEP 1: DEMONSTRATE CLASSES
        Student.displayCollege();

        Employee e = new Employee();

        Product p = new Product();

        Demo d = new Demo();

        Test t = new Test();
        t.nonStaticMethod();

        // STEP 2: VOID METHODS

        calculateTravelExpenses(2000, 1500, 3000);
        calculateAnnualSalary(30000);
        calculateBill(5, 100);
        calculateInterest(10000, 5, 2);
        calculateArea(10, 20);
        calculateTotal(10, 20, 30);
        swap(10, 20);

        // STEP 3: RETURN TYPE METHODS

        System.out.println("Distance: " + calculateDistance(60, 2));
        System.out.println("Final Price: " + calculateFinalPrice(1000, 10));
        System.out.println("Rent: " + calculateRent(8000, 12));
        System.out.println("Fuel Cost: " + calculateFuelCost(10, 105));
        System.out.println("Working Hours: " + calculateWorkingHours(9, 17));
        System.out.println("Internet Bill: " + calculateInternetBill(100, 2));
        System.out.println("Printing Cost: " + calculatePrintingCost(50, 5));
        System.out.println("Triangle Area: " + calculateTriangleArea(10, 5));
        System.out.println("Square Perimeter: " + calculateSquarePerimeter(5));
        System.out.println("Minutes: " + convertToMinutes(2));
    }
}
