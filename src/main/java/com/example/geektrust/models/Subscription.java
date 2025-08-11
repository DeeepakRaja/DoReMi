package com.example.geektrust.models;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Subscription {

    private LocalDate startDate;

    private final Map<String, Service> service;

    private final Map<String, LocalDate> renewalDate;

    private final Map<String, Integer> topup;

    private int renewalAmount;

    public Subscription() {
        this.service = new HashMap<>();
        this.renewalDate = new HashMap<>();
        this.topup = new HashMap<>();
    }

    public int getRenewalAmount() {
        return renewalAmount;
    }

    public void setRenewalAmount(int renewalAmount) {
        this.renewalAmount = renewalAmount;
    }

    public Map<String, Integer> getTopup() {
        return topup;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Map<String, Service> getService() {
        return service;
    }

    public Map<String, LocalDate> getRenewalDate() {
        return renewalDate;
    }
}
