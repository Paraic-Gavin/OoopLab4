package ie.atu.week6;
 import java.io.FileWriter;
 import java.io.IOException;
 import java.io.PrintWriter;
 import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file name (e.g., Students.txt): ");
        String fileName = sc.nextLine().trim();

        System.out.print("Enter an age to save: ");
        String name = sc.nextLine().trim();

        try(PrintWriter out = new PrintWriter(new FileWriter(fileName, true)))
        {
        out.println(name);
        System.out.println("Saved to" + fileName);

        }
        catch (IOException ex)
        {
        System.out.println("Could not write to file: " + ex.getMessage());}
    }
}