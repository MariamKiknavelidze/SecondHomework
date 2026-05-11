package org.example;


public class Main {

    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "მარიამი";
        student1.age = 30;
        student1.courseName = "Automation";

        System.out.println("პირველი სტუდენტის სახელია " + student1.name + " და ასაკი - " + student1.age + " წლის." + "ის გადის კურსს " + student1.courseName);

        student1.printInfo();
        student1.printStudentInfo();


//        ამოცანა #2
        Dog dog1 = new Dog();
        dog1.sound = "vaf vaf";
        dog1.legs = 4;
        System.out.println("ძაღლი ყეფის დროს გამოსცემს ხმას - " + dog1.sound);
        dog1.makeSound();


        // ამოცანა #3

        int[] numbers = {20, 40, 75, 60, 80, 90, 32, 54, 95, 105, 74};
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] >= 75) {
                System.out.println(numbers[i]);
            }
        }
//ამოცანა #4
        Test1 aboutCustomer = new Test1();
        aboutCustomer.name = "მარიამი";
        aboutCustomer.logIn();
        aboutCustomer.status(" - მოსწავლე");
        boolean canLogIn = aboutCustomer.setAge(18);
        if (canLogIn) {
            aboutCustomer.setPassword("QAZ");

        }


        // ამოცანა #5

        Bird bird = new Bird();
        bird.fly();
        bird.leg();
        bird.run();
        bird.standing();
        bird.oneLeg();
        bird.seeOneEye();
        bird.see();
    }
}