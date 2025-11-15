package com.learningSpring.InternalWorkingOfSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider" , havingValue = "razor")
public class RazorPayPaymentService implements PaymentService {

    public String run()
    {
        String payment = "Razorpay Payment";
        System.out.println("Payment from "+payment);
        return payment;
    }

}
