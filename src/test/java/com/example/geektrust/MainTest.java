package com.example.geektrust;

import com.example.geektrust.controller.DoremiController;
import com.example.geektrust.service.DoremiService;
import org.junit.jupiter.api.Test;

public class MainTest {

    private DoremiService doremiService = new DoremiService();
    private DoremiController doremiController = new DoremiController();

    @Test
    public void testReadInputStartSubscription(){
        doremiController.readInput("START_SUBSCRIPTION 25-07-2021");
    }

    @Test
    public void testReadInputAddSubscription(){
        doremiController.readInput("ADD_SUBSCRIPTION MUSIC PREMIUM");
    }

    @Test
    public void testReadInputAddTopUp(){
        doremiController.readInput("ADD_TOPUP TEN_DEVICE 3");
    }

    @Test
    public void testReadInputPrintRenewalDetails(){
        doremiController.readInput("PRINT_RENEWAL_DETAILS");
    }

    @Test
    public void testStartSubscription() {
        doremiService.startSubscription("20-02-2022");
    }

    @Test
    public void testStartSubscriptionInvalidDate() {
        doremiService.startSubscription("20-20-2022");
    }

    @Test
    public void testAddSubscription() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
    }

    @Test
    public void testAddSubscriptionDuplicateCategory() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("MUSIC", "PREMIUM");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
    }

    @Test
    public void testAddTopUp() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
        doremiService.addTopup("FOUR_DEVICE", 3);
    }

    @Test
    public void testAddTopUpDuplicateTopUp() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
        doremiService.addTopup("FOUR_DEVICE", 3);
        doremiService.addTopup("TEN_DEVICE", 3);
    }

    @Test
    public void testAddTopUpDuplicateTopUpInvalidDate() {
        doremiService.startSubscription("20-20-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
        doremiService.addTopup("FOUR_DEVICE", 3);
    }

    @Test
    public void testPrintRenewalDetailsError() {
        doremiService.printRenewalDetails();
    }

    @Test
    public void testPrintRenewalDetails() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
        doremiService.addTopup("FOUR_DEVICE", 3);
        doremiService.printRenewalDetails();
    }

    @Test
    public void testPrintRenewalDetailsTenDevice() {
        doremiService.startSubscription("20-02-2022");
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addSubscription("VIDEO", "PREMIUM");
        doremiService.addSubscription("PODCAST", "FREE");
        doremiService.addTopup("TEN_DEVICE", 3);
        doremiService.printRenewalDetails();
    }

    @Test
    public void testPrintRenewalDetailsWithoutStartDate() {
        doremiService.addSubscription("MUSIC", "PERSONAL");
        doremiService.addTopup("TEN_DEVICE", 2);
        doremiService.printRenewalDetails();
    }
}