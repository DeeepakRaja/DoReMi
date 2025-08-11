package com.example.geektrust.service;

import com.example.geektrust.constants.Constants;
import com.example.geektrust.models.Service;
import com.example.geektrust.models.Subscription;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class DoremiService {
    private final Subscription subscription = new Subscription();
    private boolean isErrorsPresent;
    private Map<String, String> errors = new LinkedHashMap<>();

    private int addSubscriptionFailed = 0;

    public void startSubscription(String date) {
        LocalDate startDate = getStartDate(date);
        if (!isErrorsPresent) {
            subscription.setStartDate(startDate);
        }
    }


    public void addSubscription(String category, String planType) {
        if (subscription.getService().containsKey(category)) {
            isErrorsPresent = true;
            errors.put(Constants.ADD_SUBSCRIPTION_FAILED, Constants.DUPLICATE_CATEGORY);
        } else if (subscription.getStartDate() == null) {
            isErrorsPresent = true;
            addSubscriptionFailed++;
            errors.put(Constants.ADD_SUBSCRIPTION_FAILED, Constants.INVALID_DATE);
        } else {
            Service service = new Service(category, planType);
            subscription.getService().put(category, service);
        }
    }

    public void addTopup(String noOfDevices, int noOfMonths) {
        if (!subscription.getTopup().isEmpty()) {
            isErrorsPresent = true;
            errors.put(Constants.ADD_TOPUP_FAILED, Constants.DUPLICATE_TOPUP);
        } else if (subscription.getStartDate() == null) {
            isErrorsPresent = true;
            errors.put(Constants.ADD_TOPUP_FAILED, Constants.INVALID_DATE);
        } else if (subscription.getService().isEmpty()) {
            isErrorsPresent = true;
            errors.put(Constants.ADD_TOPUP_FAILED, Constants.SUBSCRIPTIONS_NOT_FOUND);
        } else {
            subscription.getTopup().put(noOfDevices, noOfMonths);
        }
    }

    public void printRenewalDetails() {
        if (isErrorsPresent) {
            printErrors();
        }
        if (subscription.getService().isEmpty()) {
            System.out.println(Constants.SUBSCRIPTIONS_NOT_FOUND);
        } else {
            calculateRenewalDate();
            calculateRenewalAmount();
            subscription.getRenewalDate().forEach((key, date) -> {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                String stringDate = date.format(formatter);
                System.out.println(Constants.RENEWAL_REMINDER + "\t" + key + "\t" + stringDate);
            });
            System.out.println("RENEWAL_AMOUNT\t" + subscription.getRenewalAmount());
        }
    }

    private void printErrors() {
        errors.forEach((key, value) -> {
            if (key.equalsIgnoreCase(Constants.INVALID_DATE)) {
                System.out.println(value);
            } else if (key.equalsIgnoreCase(Constants.ADD_SUBSCRIPTION_FAILED)
                    && value.equalsIgnoreCase(Constants.INVALID_DATE)) {
                for (int i = 0; i < addSubscriptionFailed; i++) {
                    System.out.println(key + "\t" + value);
                }
            } else {
                System.out.println(key + "\t" + value);
            }
        });
    }

    private void calculateRenewalAmount() {
        final int[] renewalAmount = {0};
        subscription.getService().forEach((key, value) -> {
            String category = value.getCategory();
            String planType = value.getPlanType();
            renewalAmount[0] = renewalAmount[0] + getRenewalAmount(category, planType);
        });
        subscription.getTopup().forEach((key, value) -> {
            if (key.equalsIgnoreCase(Constants.FOUR_DEVICES)) {
                renewalAmount[0] += Constants.FIFTY * value;
            } else if (key.equalsIgnoreCase(Constants.TEN_DEVICES)) {
                renewalAmount[0] += Constants.HUNDRED * value;
            }
        });
        subscription.setRenewalAmount(renewalAmount[0]);
    }

    private int getRenewalAmount(String category, String planType) {
        int renewalAmount = 0;
        if (category.equalsIgnoreCase(Constants.CATEGORY_MUSIC)) {
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PERSONAL) ? Constants.HUNDRED : renewalAmount;
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PREMIUM) ? Constants.TWO_FIFTY : renewalAmount;
        } else if (category.equalsIgnoreCase(Constants.CATEGORY_VIDEO)) {
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PERSONAL) ? Constants.TWO_HUNDRED : renewalAmount;
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PREMIUM) ? Constants.FIVE_HUNDRED : renewalAmount;
        } else if (category.equalsIgnoreCase(Constants.CATEGORY_PODCAST)) {
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PERSONAL) ? Constants.HUNDRED : renewalAmount;
            renewalAmount = planType.equalsIgnoreCase(Constants.PLAN_TYPE_PREMIUM) ? Constants.THREE_HUNDRED : renewalAmount;
        }
        return renewalAmount;
    }

    private void calculateRenewalDate() {
        subscription.getService().entrySet().forEach(service -> {
            subscription.getRenewalDate().put(service.getKey(), getRenewalDate(service.getValue().getPlanType()));
        });
    }

    private LocalDate getRenewalDate(String planType) {
        LocalDate renewalDate = subscription.getStartDate();
        if (planType.equalsIgnoreCase(Constants.PLAN_TYPE_FREE) || planType.equalsIgnoreCase(Constants.PLAN_TYPE_PERSONAL)) {
            renewalDate = renewalDate.plusMonths(Constants.ONE_MONTHS);
        } else if (planType.equalsIgnoreCase(Constants.PLAN_TYPE_PREMIUM)) {
            renewalDate = renewalDate.plusMonths(Constants.THREE_MONTHS);
        }
        renewalDate = renewalDate.minusDays(Constants.TEN);
        return renewalDate;
    }

    private LocalDate getStartDate(String startDate) {
        LocalDate date = LocalDate.now();
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            date = LocalDate.parse(startDate, formatter);
        } catch (Exception e) {
            isErrorsPresent = true;
            errors.put(Constants.INVALID_DATE, Constants.INVALID_DATE);
        }
        return date;
    }
}
