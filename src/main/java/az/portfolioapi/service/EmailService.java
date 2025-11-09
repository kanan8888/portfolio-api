package az.portfolioapi.service;

import az.portfolioapi.dto.email.EmailMessageRequest;

public interface EmailService {

    void sendMessage(EmailMessageRequest request);
}
