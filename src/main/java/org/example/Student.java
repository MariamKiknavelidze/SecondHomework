package org.example;

public class Student extends Person{
   String courseName;

   public void printStudentInfo() {
      System.out.println("პირველი სტუდენტის სახელია " + name + " და ასაკი - " + age + " წლის." + "ის გადის კურსს " + courseName );

   }
}
