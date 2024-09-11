package com.saucedemo.Utilies;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collectors;

public class randomZipCodeGenerator {
        private static final int numbersToGenerate = 5; // Number of random numbers to generate
        private static final int minimumVal = 0; // Minimum value of the random number
        private static final int maximumVal = 9; // Maximum value of the random number

        private static final Random random = new Random();

        private static int generateRandomNumber(int min, int max) {
            return random.nextInt(max - min + 1) + min;
        }

        public static String generateZipCodes() {
            StringBuilder zipCodes = new StringBuilder();
            for (int i = 0; i < numbersToGenerate; i++) {
                zipCodes.append(generateRandomNumber(minimumVal, maximumVal));
            }
            return zipCodes.toString();
        }
}
