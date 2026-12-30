int num = 10;

if (num > 0) {
    System.out.println("Positive Number");
}

int num = 25;

if (num % 5 == 0) {
    System.out.println("Divisible by 5");
}

int num = 12;

if (num % 2 == 0) {
    System.out.println("Even Number");
}

int age = 20;

if (age >= 18) {
    System.out.println("Eligible to Vote");
}

int num = 25;

if (num >= 10 && num <= 50) {
    System.out.println("Number is between 10 and 50");
}

int age = 20;

if (age >= 18) {
    System.out.println("Eligible for Driving License");
}

int num = 45;

if (num >= 10 && num <= 99) {
    System.out.println("Two Digit Number");
}

int hours = 5;
int fee = hours * 20;

if (hours > 3) {
    fee = fee + 50;
}

System.out.println("Parking Fee: " + fee);

Parking Fee: 150

int num = 707;

int first = num / 100;
int last = num % 10;

if (num >= 100 && num <= 999 &&
    num % 7 == 0 && first == last) {
    System.out.println("Secret Number");
}
Secret Number


int students = 85;
int buses = (students + 39) / 40;

System.out.println("Buses Required: " + buses);

Buses Required: 3

int trees = 10;
int water = 18;

int required = trees * 2;

if (water < required) {
    int extra = required - water;
    System.out.println("Extra Water Needed: " + extra + " litres");
}
Extra Water Needed: 2 litres

int capacity = 100;
int water = 85;
int addedWater = 20;

int total = water + addedWater;

if (total > capacity) {
    int overflow = total - capacity;
    System.out.println("Overflow: " + overflow + " litres");
}
int capacity = 100;
int water = 85;
int addedWater = 20;

int total = water + addedWater;

if (total > capacity) {
    int overflow = total - capacity;
    System.out.println("Overflow: " + overflow + " litres");
}
Overflow: 5 litres

int maxWeight = 15;
int currentWeight = 12;
int addedWeight = 5;

int total = currentWeight + addedWeight;

if (total > maxWeight) {
    int excess = total - maxWeight;
    System.out.println("Exceeded by " + excess + " kg");
}
Exceeded by 2 kg

int chocolates = 53;
int students = 8;

if (chocolates % students == 0) {
    System.out.println("Distribution Possible");
} else {
    System.out.println("Distribution Not Possible");
}
Distribution Not Possible

int packages = 15;
int capacity = 4;
int trips = 3;

int delivered = capacity * trips;

if (delivered >= packages) {
    System.out.println("All Deliveries Possible");
} else {
    System.out.println("More Trips Required");
}

More Trips Required
int seats = 50;
int men = 18;

int women = men * 2;
int children = seats - men - women;

if (children >= 0) {
    System.out.println("All Passengers Fit");
} else {
    System.out.println("Passengers Cannot Fit");
}
All Passengers Fit


Passengers Cannot Fit

int total = 50;

int blue = 10;
int red = blue * 2;
int green = blue + 5;

int sum = blue + red + green;

if (sum == total) {
    System.out.println("Conditions Satisfied");
} else {
    System.out.println("Conditions Not Satisfied");
}
Conditions Not Satisfied

int num = 54;

if (num >= 1 && num <= 100 &&
    num % 4 == 0 && num % 6 == 0 &&
    num % 8 != 0 && num % 10 == 2) {
    System.out.println("Secret Number");
} else {
    System.out.println("Not a Secret Number");
}
int num = 54;

if (num >= 1 && num <= 100 &&
    num % 4 == 0 && num % 6 == 0 &&
    num % 8 != 0 && num % 10 == 2) {
    System.out.println("Secret Number");
} else {
    System.out.println("Not a Secret Number");
}

int marks = 82;

if (marks >= 90 && marks <= 100) {
    System.out.println("Outstanding");
} else if (marks >= 75) {
    System.out.println("Excellent");
} else if (marks >= 60) {
    System.out.println("Good");
} else if (marks >= 40) {
    System.out.println("Average");
} else if (marks >= 0) {
    System.out.println("Fail");
} else {
    System.out.println("Invalid Marks");
}

Excellent

int age = 65;

if (age >= 60) {
    System.out.println("Senior Citizen Boarding");
} else if (age >= 18) {
    System.out.println("Regular Boarding");
} else if (age >= 5) {
    System.out.println("Child Boarding");
} else if (age >= 0) {
    System.out.println("Infant Boarding");
} else {
    System.out.println("Invalid Age");
}

Senior Citizen Boarding

int speed = 75;

if (speed >= 100) {
    System.out.println("Excellent");
} else if (speed >= 50) {
    System.out.println("Very Good");
} else if (speed >= 20) {
    System.out.println("Good");
} else if (speed >= 5) {
    System.out.println("Slow");
} else if (speed >= 0) {
    System.out.println("Very Slow");
} else {
    System.out.println("Invalid Speed");
}

Very Good

int battery = 15;

if (battery >= 80 && battery <= 100) {
    System.out.println("Battery Full");
} else if (battery >= 50) {
    System.out.println("Battery Good");
} else if (battery >= 20) {
    System.out.println("Battery Low");
} else if (battery >= 1) {
    System.out.println("Critical Battery");
} else if (battery == 0) {
    System.out.println("Phone Switched Off");
} else {
    System.out.println("Invalid Battery");
}Critical Battery

