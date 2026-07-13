package util;

import java.util.Scanner;

public class Input {

    private static Scanner scanner = new Scanner(System.in);

    public static int getInt(String message) {
        System.out.print(message);
        return scanner.nextInt();
    }

    public static String getString(String message) {
        scanner.nextLine();
        System.out.print(message);
        return scanner.nextLine();
    }

}