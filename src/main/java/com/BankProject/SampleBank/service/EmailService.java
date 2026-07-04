package com.BankProject.SampleBank.service;

import com.BankProject.SampleBank.dto.EmailDetails;

public interface EmailService {
    void SendEmailAlert(EmailDetails emailDetails);
}
