package com.example.geektrust;

import com.example.geektrust.controller.DoremiController;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private DoremiController doremiController=new DoremiController();

    public static void main(String[] args) {
        Main main = new Main();
        main.run(args[0]);
    }

    public void run(String path) {
        try {
            FileInputStream fis = new FileInputStream(path);
            Scanner sc = new Scanner(fis); // file to be scanned
            while (sc.hasNextLine()) {
                doremiController.readInput(sc.nextLine());
            }
            sc.close(); // closes the scanner
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
