package com.example.geektrust.models;

public class Service {
    private final String category;
    private final String planType;

    public Service(String category, String planType) {
        this.category = category;
        this.planType = planType;
    }

    public String getCategory() {
        return category;
    }

    public String getPlanType() {
        return planType;
    }
}
