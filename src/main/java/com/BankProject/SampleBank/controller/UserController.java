package com.BankProject.SampleBank.controller;

import com.BankProject.SampleBank.dto.BankResponse;
import com.BankProject.SampleBank.dto.CreditDebitRequest;
import com.BankProject.SampleBank.dto.EnquiryRequest;
import com.BankProject.SampleBank.dto.UserRequest;
import com.BankProject.SampleBank.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")

@Tag(
        name = "User Banking APIs",
        description = "APIs for account creation, balance enquiry, credit and debit operations"
)

public class UserController {

    @Autowired
    UserService userService;


    @Operation(
            summary = "Create New Bank Account",
            description = "Creates a new user bank account"
    )
    @PostMapping("/create")
    public BankResponse createAccount(@RequestBody UserRequest userRequest){
        return userService.createAccount(userRequest);
    }


    @Operation(
            summary = "Balance Enquiry",
            description = "Fetches account balance using account details"
    )
    @PostMapping("/balance-enquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest request){
        return userService.balanceEnquiry(request);
    }


    @Operation(
            summary = "Account Name Enquiry",
            description = "Fetches account holder name"
    )
    @PostMapping("/name-enquiry")
    public String nameEnquiry(@RequestBody EnquiryRequest request){
        return userService.nameEnquiry(request);
    }


    @Operation(
            summary = "Credit Amount",
            description = "Credits amount into a bank account"
    )
    @PostMapping("/credit")
    public BankResponse creditAccount(@RequestBody CreditDebitRequest request){
        return userService.creditAccount(request);
    }


    @Operation(
            summary = "Debit Amount",
            description = "Debits amount from a bank account"
    )
    @PostMapping("/debit")
    public BankResponse debitAccount(@RequestBody CreditDebitRequest request){
        return userService.debitAccount(request);
    }

}