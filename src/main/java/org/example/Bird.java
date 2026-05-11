package org.example;

public class Bird implements Eyes,Fly,Legs{
    @Override
    public void fly() {
        System.out.println("ჩიტებს შეუძლიათ ფრენა");
    }

    @Override
    public void run() {
        System.out.println("ზოგიერთ ფრინველს შეუძლია სირბილი ");
    }

    @Override
    public void standing() {
        System.out.println("ზოგიერთ ფრინველს შეუძლიია დგომა");
    }

    @Override
    public void leg() {
        System.out.println("ყველა ჩიტს აქვს 2 ფეხი");
    }

    @Override
    public void oneLeg() {
        System.out.println("ზოგიერთ ჩიტს აქვს 1 ფეხი, თუ დაუზიანდა");
    }

    @Override
    public void see() {
        System.out.println("ჩიტები ხედავენ ორივე თვალით");
    }

    @Override
    public void seeOneEye() {
        System.out.println("თუ ჩიტს თვალი აქვს დაზიანებული,შეიძლება ხედავდეს მხოლოდ ერთი თვალით");
    }
}
