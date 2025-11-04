package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        List<Person> people = new ArrayList<>();
        people.add(new Person("Matt", "Christenson", 43));
        people.add(new Person("Sarah", "Nguyen", 29));
        people.add(new Person("James", "Anderson", 35));
        people.add(new Person("Olivia", "Hernandez", 27));
        people.add(new Person("James", "Lopez", 33));          // duplicate first name
        people.add(new Person("Daniel", "Kim", 51));
        people.add(new Person("Sophia", "Lopez", 25));          // duplicate last name
        people.add(new Person("Ethan", "Williams", 40));
        people.add(new Person("Ava", "Patel", 22));
        people.add(new Person("Michael", "Brown", 47));
        people.add(new Person("Isabella", "Brown", 31));        // duplicate last name
        people.add(new Person("Benjamin", "Jones", 38));
        people.add(new Person("Charlotte", "Martinez", 25));
        people.add(new Person("Amelia", "Rodriguez", 36));
        people.add(new Person("Lucas", "Miller", 41));
        people.add(new Person("Mia", "Wilson", 28));
        people.add(new Person("Henry", "Moore", 34));
        people.add(new Person("Matt", "Taylor", 30));           // duplicate first name
        people.add(new Person("Alexander", "White", 45));
        people.add(new Person("Olivia", "Thomas", 24));         // duplicate first name

        while(true){
            String command = ConsoleHelper.promptForString("Please enter a name to search for, or 'exit' to quit.").toLowerCase();
            if(command.equalsIgnoreCase("exit") || command.equalsIgnoreCase("quit")) {
                break;
            }
            List<Person> results = new ArrayList<>();
            for(Person p: people){
                if(p.getFullName().toLowerCase().contains(command)){
                    results.add(p);
                }
            }

            System.out.println("We found the following people with that name");
            for(Person p: results){
                System.out.println(p);
            }
        }

        System.out.println("Have a great day!");

    }

    public static int doSomethingWithAPairOfInts(int a, int b){
        return a + b;


    }
    // (a, b) -> a + b

    public static int doSomethingWithOneInt(int a){
        return -a;
    }

    // a -> -a

}