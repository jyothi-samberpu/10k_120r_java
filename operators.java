
public class operators {
    public static void main(String[] args) {

        // Part 1: Logical Operators

        // 1. Check whether a number is between 10 and 50
        int n1 = 25;
        System.out.println(n1 >= 10 && n1 <= 50); // true

        // 2. Check whether a number is divisible by 3 or 5
        int n2 = 15;
        System.out.println(n2 % 3 == 0 || n2 % 5 == 0); // true

        // 3. Check whether a person is not eligible for voting
        int age1 = 16;
        System.out.println(!(age1 >= 18)); // true

        // 4. Check whether a student passed both Java and SQL
        int java = 65;
        int sql = 35;
        System.out.println(java >= 40 && sql >= 40); // false

        // 5. Check whether a person can travel by bus or train
        boolean bus = true;
        boolean train = false;
        System.out.println(bus || train); // true

        // Part 2: Ternary Operator

        // 1. Check whether a student passed or failed (marks >= 40)
        int marks1 = 45;
        String result1 = marks1 >= 40 ? "Pass" : "Fail";
        System.out.println(result1); // Pass

        // 2. Find the largest of two numbers
        int a = 25;
        int b = 40;
        int largest = a > b ? a : b;
        System.out.println(largest); // 40

        // 3. Check voting eligibility (age = 20)
        int age2 = 20;
        String result2 = age2 >= 18 ? "Eligible" : "Not Eligible";
        System.out.println(result2); // Eligible

        // 4. Check whether a student passed or failed
        // Passing marks are 35 (marks = 28)
        int marks2 = 28;
        String result3 = marks2 >= 35 ? "Pass" : "Fail";
        System.out.println(result3); // Fail

        // 5. Check whether a number is divisible by 5
        int num = 45;
        String result4 = num % 5 == 0
                ? "Divisible by 5"
                : "Not Divisible by 5";
        System.out.println(result4); // Divisible by 5

        // 6. Assign grades based on marks
        // 90-100 -> A
        // 75-89  -> B
        // 60-74  -> C
        // 35-59  -> D
        // Below 35 -> Fail

        int marks3 = 85;

        String grade = marks3 >= 90 && marks3 <= 100 ? "A" :
                       marks3 >= 75 ? "B" :
                       marks3 >= 60 ? "C" :
                       marks3 >= 35 ? "D" :
                       marks3 >= 0 ? "Fail" : "Invalid Marks";

        System.out.println(grade); // B

        // 7. Check age category
        int age3 = 15;

        String category = age3 <= 12 ? "Child" :
                          age3 <= 19 ? "Teenager" :
                          age3 <= 59 ? "Adult" :
                          age3 >= 60 ? "Senior Citizen" :
                          "Invalid Age";

        System.out.println(category); // Teenager
    }
}
