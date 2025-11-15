package com.learningSpring.InternalWorkingOfSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "stripe")
public class StripePaymentService implements PaymentService{

    @Override
    public String run() {
        String payment = "Stripe Payment";
        System.out.println("Payment from "+payment);
        return payment;
    }
}
