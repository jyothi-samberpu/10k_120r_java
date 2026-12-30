int n = 25;
System.out.println(n >= 10 && n <= 50); //True

int n = 15;
System.out.println(n % 3 == 0 || n % 5 == 0);//5

int age = 16;
System.out.println(!(age >= 18)); //false

int java = 65;
int sql = 35;
System.out.println(java >= 40 && sql >= 40);//false

boolean bus = true;
boolean train = false;
System.out.println(bus || train);//bus

int marks = 45;
String result = marks >= 40 ? "Pass" : "Fail";
System.out.println(result);//pass


int a = 25;
int b = 40;
int largest = a > b ? a : b;
System.out.println(largest);//4

int age = 20;
String result = age >= 18 ? "Eligible" : "Not Eligible";
System.out.println(result);//Eligible

int marks = 28;
String result = marks >= 35 ? "Pass" : "Fail";
System.out.println(result);

int num = 45;
String result = num % 5 == 0 ? "Divisible by 5" : "Not Divisible by 5";
System.out.println(result);

int marks = 85;
String grade = marks >= 90 ? "A" :
               marks >= 75 ? "B" :
               marks >= 60 ? "C" :
               marks >= 35 ? "D" : "Fail";
System.out.println(grade);

int age = 15;
String category = age <= 12 ? "Child" :
                  age <= 19 ? "Teenager" :
                  age <= 59 ? "Adult" : "Senior Citizen";
System.out.println(category);
o/p:Teenager
