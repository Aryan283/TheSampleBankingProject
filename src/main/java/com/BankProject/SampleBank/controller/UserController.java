package com.BankProject.SampleBank.controller;

import com.BankProject.SampleBank.dto.BankResponse;
import com.BankProject.SampleBank.dto.CreditDebitRequest;
import com.BankProject.SampleBank.dto.EnquiryRequest;
import com.BankProject.SampleBank.dto.UserRequest;
import com.BankProject.SampleBank.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// Handles API Logic and routing
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService userService;


    //this method is of type public <data type> method_name (for eg public int mymethod)
    @PostMapping
    public BankResponse createAccount(@RequestBody UserRequest userRequest){
            return userService.createAccount(userRequest);
    }

    @GetMapping("/balanceEnquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest request){
        return userService.balanceEnquiry(request);
    }

    @GetMapping("/nameEnquiry")
    public String nameEnquiry(@RequestBody EnquiryRequest request){
        return userService.nameEnquiry(request);
    }

    @PostMapping("/credit")
    public BankResponse creditAccount(@RequestBody CreditDebitRequest request){
        return userService.creditAccount(request);
    }

    @PostMapping("/debit")
    public BankResponse debitAccount(@RequestBody CreditDebitRequest request){
        return userService.debitAccount(request);
    }

}
