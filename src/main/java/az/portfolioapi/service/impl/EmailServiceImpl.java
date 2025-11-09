package az.portfolioapi.service.impl;

import az.portfolioapi.dto.email.EmailMessageRequest;
import az.portfolioapi.exception.custom.email.EmailSendingException;
import az.portfolioapi.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.MailException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Async
    @Override
    public void sendMessage(EmailMessageRequest request) {
        if (request.isHtml()) {
            sendHtmlEmail(request.getTo(), request.getSubject(), request.getBody());
        } else {
            sendPlainTextEmail(request.getTo(), request.getSubject(), request.getBody());
        }
    }


    private void sendPlainTextEmail(List<String> recipients, String subject, String text) {
        List<String> failedRecipients = new ArrayList<>();

        for (String to : recipients) {
            try {
                SimpleMailMessage mailMessage = new SimpleMailMessage();
                mailMessage.setTo(to);
                mailMessage.setSubject(subject);
                mailMessage.setText(text);
                mailSender.send(mailMessage);
            } catch (MailAuthenticationException e) {
                logAndCollectFailed("authentication", "plain text", to, e, failedRecipients);
            } catch (MailSendException e) {
                logAndCollectFailed("send", "plain text", to, e, failedRecipients);
            } catch (MailException e) {
                logAndCollectFailed("mail", "plain text", to, e, failedRecipients);
            } catch (Exception e) {
                logAndCollectFailed("unexpected", "plain text", to, e, failedRecipients);
            }
        }

        if (!failedRecipients.isEmpty()) {
            throw new EmailSendingException(failedRecipients);
        }
    }

    private void sendHtmlEmail(List<String> recipients, String subject, String htmlContent) {
        List<String> failedRecipients = new ArrayList<>();

        for (String to : recipients) {
            try {
                MimeMessage mimeMessage = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(htmlContent, true);
                mailSender.send(mimeMessage);
            } catch (MailAuthenticationException e) {
                logAndCollectFailed("authentication", "HTML", to, e, failedRecipients);
            } catch (MailSendException | MessagingException e) {
                logAndCollectFailed("send", "HTML", to, e, failedRecipients);
            } catch (MailException e) {
                logAndCollectFailed("mail", "HTML", to, e, failedRecipients);
            } catch (Exception e) {
                logAndCollectFailed("unexpected", "HTML", to, e, failedRecipients);
            }
        }

        if (!failedRecipients.isEmpty()) {
            throw new EmailSendingException(failedRecipients);
        }
    }


    private void logAndCollectFailed(String errorType, String format, String recipient, Exception e, List<String> failedRecipients) {
        log.error("Error type: '{}'. Failed to send {} email to '{}': {}", errorType, format, recipient, e.getMessage(), e);
        failedRecipients.add(recipient);
    }
}
