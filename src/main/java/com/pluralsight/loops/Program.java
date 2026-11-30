package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();

        people.add(new Person("Sarah", "Johnson", 25));
        people.add(new Person("Michael", "Smith", 32));
        people.add(new Person("Emma", "Brown", 19));
        people.add(new Person("David", "Wilson", 45));
        people.add(new Person("Sophia", "Davis", 28));
        people.add(new Person("James", "Miller", 36));
        people.add(new Person("Sarah", "Taylor", 22));
        people.add(new Person("Daniel", "Anderson", 50));
        people.add(new Person("Olivia", "Smith", 18));
        people.add(new Person("Noah", "Thomas", 30));

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a first or last name: ");
        String searchName = scanner.nextLine();

        List<Person> matches = new ArrayList<>();

        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {
                matches.add(person);
            }
        }

        for (Person person : matches) {
            System.out.println(person.getFirstName() + " " + person.getLastName());
        }

        int totalAge = 0;

        for (Person person : people) {
            totalAge += person.getAge();
        }

        double averageAge = (double) totalAge / people.size();

        System.out.println("Average age: " + averageAge);
    }

}
