package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.CreateOrderResponse;
import com.app.matrimony.dto.VerifyPaymentRequest;
import com.app.matrimony.entity.PaymentStatus;
import com.app.matrimony.entity.PaymentTransaction;
import com.app.matrimony.entity.SubscriptionPlan;
import com.app.matrimony.entity.UserSubscription;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.PaymentTransactionRepository;
import com.app.matrimony.repository.SubscriptionPlanRepository;
import com.app.matrimony.repository.UserSubscriptionRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final SubscriptionPlanRepository planRepo;
    private final UserSubscriptionRepository userSubRepo;
    private final PaymentTransactionRepository paymentRepo;

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    // ================= CREATE ORDER =================
    public CreateOrderResponse createOrder(Long planId, JwtUserDetails user) throws Exception {

        SubscriptionPlan plan = planRepo.findById(planId)
                .orElseThrow(() -> new NotFoundException("Plan not found"));

        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        // ✅ amount in paisa (integer)
        int amount = (int) (plan.getPrice() * 100);

        JSONObject options = new JSONObject();
        options.put("amount", amount);
        options.put("currency", "INR");
        options.put("receipt", "sub_" + System.currentTimeMillis());

        Order razorOrder = client.orders.create(options);

        // ✅ Save transaction
        PaymentTransaction txn = new PaymentTransaction();
        txn.setOrderId(razorOrder.get("id").toString());
        txn.setPlanId(planId);
        txn.setUserId(user.getId());
        txn.setStatus(PaymentStatus.CREATED);

        paymentRepo.save(txn);

        return new CreateOrderResponse(
                razorOrder.get("id").toString(),
                amount,
                "INR",
                keyId
        );
    }

    // ================= VERIFY PAYMENT =================
    public String verifyPayment(VerifyPaymentRequest dto, JwtUserDetails user) {

        // 🔍 Step 1: Fetch transaction using Razorpay Order ID
        PaymentTransaction txn = paymentRepo.findByOrderId(dto.getRazorpayOrderId())
                .orElseThrow(() -> new NotFoundException("Transaction not found"));

        try {
            // 🔍 Step 2: Prepare verification payload
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", dto.getRazorpayOrderId());
            options.put("razorpay_payment_id", dto.getRazorpayPaymentId());
            options.put("razorpay_signature", dto.getRazorpaySignature());

            // 🔐 Step 3: Verify signature using Razorpay SDK
            Utils.verifyPaymentSignature(options, keySecret);

        } catch (Exception e) {
            // ❌ Signature failed
            txn.setStatus(PaymentStatus.FAILED);
            paymentRepo.save(txn);

            throw new BadRequestException("Payment verification failed: Invalid signature");
        }

        // 🔐 Step 4: Prevent duplicate processing
        if (txn.getStatus() == PaymentStatus.SUCCESS) {
            return "Payment already processed";
        }

        // 🔐 Step 5: Extra validation (security)
        if (!txn.getUserId().equals(user.getId())) {
            throw new BadRequestException("User mismatch");
        }

        // ✅ Step 6: Mark success
        txn.setPaymentId(dto.getRazorpayPaymentId());
        txn.setSignature(dto.getRazorpaySignature());
        txn.setStatus(PaymentStatus.SUCCESS);

        paymentRepo.save(txn);

        // ✅ Step 7: Activate subscription
        activateSubscription(user.getId(), txn.getPlanId());

        return "Payment Successful & Subscription Activated";
    }

    // ================= ACTIVATE SUBSCRIPTION =================
    private void activateSubscription(Long userId, Long planId) {

        SubscriptionPlan plan = planRepo.findById(planId)
                .orElseThrow(() -> new NotFoundException("Plan not found"));

        // ✅ Expire old subscription (if exists)
        userSubRepo.findByUserId(userId).ifPresent(oldSub -> {
            oldSub.setEndDate(LocalDate.now());
            userSubRepo.save(oldSub);
        });

        // ✅ Create new subscription
        UserSubscription sub = new UserSubscription();
        sub.setUserId(userId);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusDays(plan.getDurationDays()));
        sub.setContactsUsed(0);

        userSubRepo.save(sub);
    }
}