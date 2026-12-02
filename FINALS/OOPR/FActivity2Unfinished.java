import java.util.ArrayList;
public class FActivity2Unfinished {
//PROGRAM 1 ANIMAL SOUND SIMULATOR
private static class AnimalDemo {
    private static abstract class Animal{
        private String name;
        public Animal(String name){this.name=name;}
        public String getName(){return name;}
        public abstract String makeSound();
    }

    private static class Dog extends Animal{
        public Dog(String name){super(name);}
        @Override
        public String makeSound(){return "Bark";}
    }

    private static class Cat extends Animal{
        public Cat(String name){super(name);}
        @Override
        public String makeSound(){return "Meow";}
    }

    public static void run(){
        Animal dog = new Dog("Bruno");
        Animal cat = new Cat("Luna");

        System.out.printf("%s: %s%n", dog.getName(), dog.makeSound());
        System.out.printf("%s: %s", cat.getName(), cat.makeSound());
    }
}
//PROGRAM 2 AREA CALCULATOR
private static class ShapeDemo {
    private static abstract class Shape{
        private String name;
        public Shape(String name){this.name=name;}
        public String getName(){return name;}
        public abstract double calculateArea();
    }

    private static class Rectangle extends Shape{
        private double length;
        private double width;

        public Rectangle(double length, double width){
            super(String.format("Rectangle (%.0f x %.0f)", length, width));
            this.length = length;
            this.width = width;
        }

        @Override
        public double calculateArea(){return length*width;}
    }

    private static class Circle extends Shape{
        private double radius;

        public Circle(double radius){
            super(String.format("Circle  (radius %.0f)", radius));
            this.radius = radius;
        }

        @Override
        public double calculateArea(){return Math.PI*radius*radius;}
    }

    public static void run(){
        Shape rectangle = new Rectangle(5,4);
        Shape circle = new Circle(3);

        System.out.printf("%s: %.2f%n", rectangle.getName(), rectangle.calculateArea());
        System.out.printf("%s: %.2f", circle.getName(), circle.calculateArea());
    }
}
//PROGRAM 3 EMPLOYEE PAY CALCULATOR
private static class EmployeeDemo {
    private static abstract class Employee{
        private String employeeID;
        private String name;

        public Employee(String employeeID, String name){
            this.employeeID = employeeID;
            this.name = name;
        }

        public String getEmployeeID(){return employeeID;}
        public String getName(){return name;}
        public abstract double calculatePay();
    }

    private static class SalariedEmployee extends Employee{
        private double fixedPay;

        public SalariedEmployee(String employeeID, String name, double fixedPay){
            super(employeeID, name);
            this.fixedPay = fixedPay;
        }

        @Override 
        public double calculatePay(){return fixedPay;}
    }

    private static class HourlyEmployee extends Employee{
        private double hoursWorked;
        private double hourlyRate;

        public HourlyEmployee(String employeeID, String name, double hoursWorked, double hourlyRate){
            super(employeeID, name);
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        public double getHoursWorked(){return hoursWorked;}
        public double getHourlyRate(){return hourlyRate;}

        @Override 
        public double calculatePay(){return hoursWorked * hourlyRate;}
    }

    public static void run(){
        Employee fixed = new SalariedEmployee("E101", "Ana", 15000.00);
        Employee hourly = new HourlyEmployee("E102", "Ben", 20, 200);

        System.out.printf("%s | %s | PHP %.2f%n", fixed.getEmployeeID(), fixed.getName(), fixed.calculatePay());
        HourlyEmployee temp = (HourlyEmployee) hourly;
        System.out.printf("%s | %s | PHP %.2f (%.0f hours at PHP %.0f per hour)", hourly.getEmployeeID(), hourly.getName(),hourly.calculatePay(), temp.getHoursWorked(), temp.getHourlyRate());
    }
}
//PROGRAM 4 DELIVERY FEE CALCULATOR
private static class DeliveryDemo {
    private static abstract class Delivery{
        private String trackingNumber;
        public Delivery(String trackingNumber){this.trackingNumber=trackingNumber;}
        public String getTrackingNumber(){return trackingNumber;}
        public abstract double calculateFee();
    }

    private static class StandardDelivery extends Delivery{
        private double baseFee;

        public StandardDelivery(String trackingNumber, double baseFee){
            super(trackingNumber);
            this.baseFee = baseFee;
        }

        @Override 
        public double calculateFee(){return baseFee;}
    }

    private static class ExpressDelivery extends Delivery{
        private double baseFee;
        private double expressSurcharge;

        public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge){
            super(trackingNumber);
            this.baseFee = baseFee;
            this.expressSurcharge = expressSurcharge;
        }
        public double getBaseFee(){return baseFee;}
        public double getExpressSurcharge(){return expressSurcharge;}

        @Override 
        public double calculateFee(){return baseFee+expressSurcharge;}
    }

    public static void run(){
        Delivery standard = new StandardDelivery("D101", 80);
        Delivery express = new ExpressDelivery("D102", 80, 50);
        ExpressDelivery tempexpr = (ExpressDelivery) express;
        System.out.printf("%s | Standard | PHP %.2f%n", standard.getTrackingNumber(), standard.calculateFee());
        System.out.printf("%s | Express | PHP %.2f (PHP %.0f base fee plus PHP %.0f surcharge)", express.getTrackingNumber(), express.calculateFee(), tempexpr.getBaseFee(), tempexpr.getExpressSurcharge());
    }
}
//PROGRAM 5 STUDENT GRADE CALCULATOR
private static class StudentDemo {
    private static abstract class Student{
        private String studentID;
        private String name;

        public Student(String studentID, String name){
            this.studentID = studentID;
            this.name = name;
        }

        public String getStudentID(){return studentID;}
        public String getName(){return name;}

        public abstract double calculateGrade();
    }

    private static class LectureStudent extends Student{
        private double quizScore;
        private double examScore;

        public LectureStudent(String studentID, String name, double quizScore, double examScore){
            super(studentID, name);
            this.quizScore = quizScore;
            this.examScore = examScore;
        }

        public double getQuizScore(){return quizScore;}
        public double getExamScore(){return examScore;}

        @Override 
        public double calculateGrade(){return (quizScore*.4)+(examScore*.6);}
    }

    private static class LabStudent extends Student{
        private double activityScore;
        private double practicalScore;

        public LabStudent(String studentID, String name, double activityScore, double practicalScore){
            super(studentID, name);
            this.activityScore = activityScore;
            this.practicalScore = practicalScore;
        }

        public double getActivityScore(){return activityScore;}
        public double getPracticalScore(){return practicalScore;}

        @Override 
        public double calculateGrade(){return (activityScore*.5)+(practicalScore*.5);}
    }

    public static void run(){
        Student s1 = new LectureStudent("S101", "Mia", 80, 90);
        Student s2 = new LabStudent("S102", "Leo", 85, 95);
        LectureStudent lecdetails = (LectureStudent) s1;
        LabStudent labdetails = (LabStudent) s2;

        System.out.printf("%s | %s | %.2f (quiz %.0f, exam %.0f)%n",
            s1.getStudentID(), s1.getName(),s1.calculateGrade(),
            lecdetails.getQuizScore(),lecdetails.getExamScore());

        System.out.printf("%s | %s | %.2f (activity %.0f, practical %.0f)",
            s2.getStudentID(), s2.getName(),s2.calculateGrade(),
            labdetails.getActivityScore(),labdetails.getPracticalScore());
    }
}
//PROGRAM 6 VEHICLE RENTAL BILLING SYSTEM
public class RentalDemo {
    private static abstract class RentalVehicle{
        private String plateNumber;
        private double rentalDays;

        public RentalVehicle(String plateNumber, double rentalDays){
            if(rentalDays<1){throw new IllegalArgumentException("Rental period must be at least 1 day!");}
            this.plateNumber = plateNumber;
            this.rentalDays = rentalDays;
        }
        @SuppressWarnings("unused")
        public String getPlateNumber(){return plateNumber;}
        public double getRentalDays(){return rentalDays;}
        public abstract double calculateRentalCost();
    }

    private static class Car extends RentalVehicle{
        private double dailyCharge = 1500;

        public Car(String plateNumber, double rentalDays){
            super(plateNumber, rentalDays);
        }

        @Override 
        public double calculateRentalCost(){return dailyCharge*getRentalDays();}
    }

    private static class Motorcycle extends RentalVehicle{
        private double dailyCharge = 600;

        public Motorcycle(String plateNumber, double rentalDays){
            super(plateNumber, rentalDays);
        }

        @Override 
        public double calculateRentalCost(){
            double total = dailyCharge*getRentalDays();
            if(getRentalDays()>=3){total*=0.9;}
            return total;
        }
    }

    private static class Van extends RentalVehicle{
        private double dailyCharge = 2000;
        private double cleaningFee = 500;

        public Van(String plateNumber, double rentalDays){
            super(plateNumber, rentalDays);
        }

        @Override 
        public double calculateRentalCost(){return dailyCharge*getRentalDays()+cleaningFee;}
    }

    public static void run(){
        double total = 0;
        RentalVehicle car = new Car("car123", 3);
        RentalVehicle motor = new Motorcycle("mot040", 3);
        RentalVehicle van = new Van("van321", 3);
        RentalVehicle[] rent = {car,motor,van};
        System.out.printf("Three days each: ");
        for(int i = 0;i<3;i++){
            System.out.printf("%s PHP %.2f",rent[i].getClass().getSimpleName(), rent[i].calculateRentalCost());
            if(i<2){System.out.printf(" | ");}
            total+=rent[i].calculateRentalCost();
        }
        System.out.printf("%nCombined Total: PHP %.2f", total);
    }
}
//PROGRAM 7 BANK ACCOUNT WITHDRAWAL SIMULATOR
public class BankDemo {
    private static abstract class BankAccount{
        @SuppressWarnings("unused")
        private String accountNumber;
        protected double balance;

        public BankAccount(String accountNumber, double balance){
            if(balance<0){throw new IllegalArgumentException("Balance cannot be below 0!");}
            this.accountNumber = accountNumber;
            this.balance = balance;
        }
        public double getBalance(){return balance;}
        protected abstract boolean withdraw(double amount);
    }

    private static class SavingsAccount extends BankAccount{
        public SavingsAccount(String accountNumber, double balance){
            super(accountNumber, balance);
        }

        @Override 
        public boolean withdraw(double amount){if(getBalance() - amount >= 500){
            balance -= amount;
            return true;
        }else return false;}
    }

    private static class CheckingAccount extends BankAccount{
        public CheckingAccount(String accountNumber, double balance){
            super(accountNumber, balance);
        }

        @Override 
        public boolean withdraw(double amount){if(getBalance() - amount - 20 >= 0){
            balance -= amount+20;
            return true;
        }else return false;}
    }

    public static void run(){
        BankAccount savings = new SavingsAccount("Save123", 1000);
        BankAccount checking = new CheckingAccount("check321", 1000);
        savings.withdraw(400);
        System.out.printf("Savings: PHP %.2f after the first attempt | ", savings.getBalance());
        savings.withdraw(200);
        System.out.printf("PHP %.2f after the second (rejected)%n", savings.getBalance());
        checking.withdraw(400);
        System.out.printf("Checking: PHP %.2f after the first attempt | ", checking.getBalance());
        checking.withdraw(200);
        System.out.printf("PHP %.2f after the second", checking.getBalance());
    }
}
//PROGRAM 8 LIBRARY LATE FEE SYSTEM
public class LibraryDemo {
    private static abstract class LibraryItem{
        @SuppressWarnings("unused")
        private String itemID;
        @SuppressWarnings("unused")
        private String title;
        private double daysOverdue;

        public LibraryItem(String itemID, String title, double daysOverdue){
            this.itemID = itemID;
            this.title = title;
            setDaysOverdue(daysOverdue);
        }
        public double getDaysOverdue(){return daysOverdue;}
        public void setDaysOverdue(double daysOverdue){
            if(daysOverdue<0){throw new IllegalArgumentException("Days Overdue cannot be negative!");}
            else this.daysOverdue = daysOverdue;}
        public abstract double calculateLateFee();
    }

    private static class Book extends LibraryItem{
        private double dailyCharge = 5;
        public Book(String itemID, String title, double daysOverdue){
            super(itemID, title, daysOverdue);
        }

        @Override 
        public double calculateLateFee(){return dailyCharge * getDaysOverdue();}
    }

    private static class Magazine extends LibraryItem{
        private double dailyCharge = 3;
        public Magazine(String itemID, String title, double daysOverdue){
            super(itemID, title, daysOverdue);
        }

        @Override 
        public double calculateLateFee(){
            if(dailyCharge*getDaysOverdue() >= 30){return 30;}
            else return dailyCharge*getDaysOverdue();
        }
    }

    private static class DVD extends LibraryItem{
        private double dailyCharge = 10;
        public DVD(String itemID, String title, double daysOverdue){
            super(itemID, title, daysOverdue);
        }

        @Override 
        public double calculateLateFee(){return dailyCharge * getDaysOverdue();}
    }

    public static void run(){
        LibraryItem book = new Book("6767", "Lord Of the Mysteries", 4);
        LibraryItem magazine = new Magazine("42069", "3 Ways to Survive the Apocalypse", 12);
        LibraryItem dvd = new DVD("1", "Superbook", 0);
        ArrayList<LibraryItem> Items = new ArrayList<>();
        Items.add(book);Items.add(magazine);Items.add(dvd);
        double total=0, overdueitems = 0;
        for(int i = 0;i<3;i++){
            System.out.printf("%s (%.0f days): PHP %.2f", Items.get(i).getClass().getSimpleName(), Items.get(i).daysOverdue, Items.get(i).calculateLateFee());
            total+=Items.get(i).calculateLateFee();
            if(Items.get(i).daysOverdue>0){overdueitems++;}
            if(i<2){System.out.printf(" | ");}
        }
        System.out.printf("%nTotal: PHP %.2f across %.0f items", total, overdueitems);
    }
}
public static void main(String[] args){
        System.out.printf("Animal Sound Simulator%n%n");
        AnimalDemo.run();
        System.out.printf("%n__________________________________________________%nArea Calculator%n%n");
        ShapeDemo.run();
        System.out.printf("%n__________________________________________________%nEmployee Pay Calculator%n%n");
        EmployeeDemo.run();
        System.out.printf("%n__________________________________________________%nDelivery Fee Calculator%n%n");
        DeliveryDemo.run();
        System.out.printf("%n__________________________________________________%nStudent Grade Calculator%n%n");
        StudentDemo.run();
        System.out.printf("%n__________________________________________________%nVehicle Rental Billing System%n%n");
        RentalDemo.run();
        System.out.printf("%n__________________________________________________%nBank Account Withdrawal Simulator%n%n");
        BankDemo.run();
        System.out.printf("%n__________________________________________________%nLibrary Late Fee System%n%n");
        LibraryDemo.run();
    }
}
