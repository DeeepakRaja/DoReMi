package com.example.geektrust.controller;

import com.example.geektrust.constants.Constants;
import com.example.geektrust.service.DoremiService;

public class DoremiController {

    private DoremiService doremiService = new DoremiService();

    public void readInput(String inputLine) {
        String[] input = inputLine.split(" ");
        if (input[0].equalsIgnoreCase(Constants.START_SUBSCRIPTION)) {
            String startDate = input[1];
            startSubscription(startDate);
        } else if (input[0].equalsIgnoreCase(Constants.ADD_SUBSCRIPTION)) {
            String category = input[1];
            String planType = input[2];
            addSubscription(category, planType);
        } else if (input[0].equalsIgnoreCase(Constants.ADD_TOPUP)) {
            String noOfDevices = input[1];
            int noOfMonths = Integer.parseInt(input[2]);
            addTopup(noOfDevices, noOfMonths);
        } else if (input[0].equalsIgnoreCase(Constants.PRINT_RENEWAL_DETAILS)) {
            printRenewalDetails();
        }
    }

    private void startSubscription(String startDate) {
        doremiService.startSubscription(startDate);
    }

    private void addSubscription(String category, String planType) {
        doremiService.addSubscription(category, planType);
    }

    private void addTopup(String noOfDevices, int noOfMonths) {
        doremiService.addTopup(noOfDevices, noOfMonths);
    }

    private void printRenewalDetails() {
        doremiService.printRenewalDetails();
    }
}
