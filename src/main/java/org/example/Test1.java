package org.example;

public class Test1 implements aboutCustomer {

    public String name;
    int age;
    private String password;

    public void setPassword(String customerPassword) {
        password = customerPassword;
        System.out.println("თქვენ შეგიძლიათ შეიყვანოთ პაროლად  " + password);
    }

    @Override
    public void status(String s) {
        System.out.println("სისტემაში დალოგინდა მომხმარებელი სტატუსით " + s);

    }

    @Override
    public void logIn() {
        System.out.println("სისტემაში დალოგინდა მომხმარებელი, რომლის სახელია " + name);

    }
    public boolean setAge(int age) {

        if (age >= 6 && age <= 18) {
            this.age = age;
            System.out.println(" თქვენ შეგიძლიათ დალოგინდეთ, რადგან ხართ " + age);
            return true;
        } else {
            System.out.println("თქვენ ვერ დალოგინდებით ");
            return false;
        }

    }
}
