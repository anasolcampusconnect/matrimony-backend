package com.app.matrimony.controller;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.VerifyPaymentRequest;
import com.app.matrimony.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // ✅ CREATE ORDER
//    @PostMapping("/create-order/{planId}")
//    public ResponseEntity<?> createOrder(@PathVariable Long planId,
//                                         @AuthenticationPrincipal JwtUserDetails user) throws Exception {
//
//        String order = paymentService.createOrder(planId,user);
//        return ResponseEntity.ok(order);
//    }
    @PostMapping("/create-order/{planId}")
    public ResponseEntity<?> createOrder(@PathVariable Long planId,
                                         @AuthenticationPrincipal JwtUserDetails user) throws Exception {
        return ResponseEntity.ok(paymentService.createOrder(planId, user));
    }

    // ✅ VERIFY PAYMENT
    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody VerifyPaymentRequest req,
                                    @AuthenticationPrincipal JwtUserDetails user) throws Exception {

        String response = paymentService.verifyPayment(req, user);
        return ResponseEntity.ok(response);
    }
}