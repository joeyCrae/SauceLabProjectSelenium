package com.saucedemo.Utilies;

import java.util.Random;

public class randomNameGenerator {
        private static final String[] firstNames = { "John", "Jane", "Alex", "Emily", "Chris", "Katie", "Michael", "Sarah", "David", "Laura"};

        private static final String[] lastNames = { "Smith", "Johnson", "Williams", "Jones", "Brown", "Davis", "Miller", "Wilson", "Moore", "Taylor"};


        public static Random random = new Random();

        public static String generateRandomFirstName() {
            return firstNames[random.nextInt(firstNames.length)];
        }

        public static String generateRandomLastName(){
            return lastNames[random.nextInt(lastNames.length)];
        }
}
