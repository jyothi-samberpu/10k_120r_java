
public class MethodsAssignment {

    // 1. Student Information
    static void studentInfo() {
        String name = "Jyothi";
        int age = 20;
        int rollNumber = 101;
        String branch = "Cyber Security";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }

    // 2. Employee Salary
    static void employeeSalary() {
        double basic = 25000, hra = 5000, da = 3000;
        System.out.println("Total Salary: " + (basic + hra + da));
    }

    // 3. Rectangle Details
    static void rectangleDetails() {
        int l = 10, b = 5;
        System.out.println("Area: " + (l * b));
        System.out.println("Perimeter: " + (2 * (l + b)));
    }

    // 4. Temperature Conversion
    static void convertTemperature() {
        double celsius = 30;
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Fahrenheit: " + fahrenheit);
    }

    // 5. Swap Numbers
    static void swapNumbers() {
        int a = 10, b = 20;
        System.out.println("Before: a=" + a + ", b=" + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After: a=" + a + ", b=" + b);
    }

    // 6. Percentage
    static void calculatePercentage() {
        int total = 600, obtained = 480;
        double percentage = obtained * 100.0 / total;
        System.out.println("Percentage: " + percentage + "%");
    }

    // 7. Product Bill
    static void generateBill() {
        double price = 1000;
        int quantity = 3;
        double discount = 10;
        double bill = price * quantity;
        bill = bill - (bill * discount / 100);
        System.out.println("Final Bill: " + bill);
    }

    // 8. Return Age
    static int getAge() {
        return 20;
    }

    // 9. Return Square
    static int getSquare() {
        int num = 5;
        return num * num;
    }

    // 10. Return Cube
    static int getCube() {
        int num = 3;
        return num * num * num;
    }

    // 11. Circle Area
    static double getCircleArea() {
        double radius = 5;
        return 3.14 * radius * radius;
    }

    // 12. Total Salary
    static double getTotalSalary() {
        double basic = 25000, hra = 5000, da = 3000;
        return basic + hra + da;
    }

    // 13. Simple Interest
    static double getSimpleInterest() {
        double p = 10000, r = 5, t = 2;
        return (p * r * t) / 100;
    }

    // 14. Final Bill
    static double getFinalBill() {
        double price = 2000;
        int quantity = 2;
        double discount = 10;
        double total = price * quantity;
        return total - (total * discount / 100);
    }

    public static void main(String[] args) {

        studentInfo();
        employeeSalary();
        rectangleDetails();
        convertTemperature();
        swapNumbers();
        calculatePercentage();
        generateBill();

        System.out.println("Age: " + getAge());
        System.out.println("Square: " + getSquare());
        System.out.println("Cube: " + getCube());
        System.out.println("Circle Area: " + getCircleArea());
        System.out.println("Total Salary: " + getTotalSalary());
        System.out.println("Simple Interest: " + getSimpleInterest());
        System.out.println("Final Bill: " + getFinalBill());
    }
}
