//package com.app.matrimony.service;
//
//
//import com.twilio.Twilio;
//import com.twilio.rest.api.v2010.account.Message;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//@Service
//public class SmsService {
//
//    @Value("${sms.account_sid}")
//    private String accountSid;
//
//    @Value("${sms.auth_token}")
//    private String authToken;
//
//    @Value("${sms.phone_number}")
//    private String fromNumber;
//
//    @PostConstruct
//    public void init() {
//        Twilio.init(accountSid, authToken);
//    }
//    public void sendSms(String to, String otp) {
//
//        Message.creator(
//                new com.twilio.type.PhoneNumber(to),
//                new com.twilio.type.PhoneNumber(fromNumber),
//                "Dear User,Your Matrimony OTP for mobile number verification is : " + otp
//        ).create();
//    }
//}

package com.app.matrimony.service;

import com.app.matrimony.exception.BadRequestException;
import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Value("${sms.account_sid}")
    private String accountSid;

    @Value("${sms.auth_token}")
    private String authToken;

    @Value("${sms.phone_number}")
    private String fromNumber;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    public void sendSms(String to, String otp) {

        try {

            Message message = Message.creator(
                    new PhoneNumber(to),
                    new PhoneNumber(fromNumber),
                    "Dear User, Your Matrimony OTP is : " + otp
            ).create();

            System.out.println("SMS SENT SUCCESSFULLY");
            System.out.println("SID : " + message.getSid());

        } catch (ApiException e) {

            System.out.println("TWILIO ERROR : " + e.getMessage());

            throw new BadRequestException(
                    "Unable to send OTP SMS : " + e.getMessage()
            );
        }
    }
}
