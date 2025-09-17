package co.com.crediya.notifications.service;

import co.com.crediya.notifications.model.ApplicationNotification;
import co.com.crediya.notifications.template.EmailTemplate;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;
import com.amazonaws.services.lambda.runtime.LambdaLogger;

public class EmailService {

    private final SesClient sesClient;
    private final EmailTemplate emailTemplate;
    private final String fromEmail;

    public EmailService() {
        this.sesClient = SesClient.builder()
                .region(Region.US_EAST_2)
                .build();
        this.emailTemplate = new EmailTemplate();
        this.fromEmail = System.getenv("FROM_EMAIL");

        if (fromEmail == null || fromEmail.isEmpty()) {
            throw new RuntimeException("FROM_EMAIL environment variable not set");
        }
    }

    public void sendStatusNotification(ApplicationNotification notification, LambdaLogger logger) {

        String subject = "Decisión de su solicitud de crédito - CrediYa";
        String htmlBody = emailTemplate.buildStatusEmail(notification);

        SendEmailRequest emailRequest = SendEmailRequest.builder()
                .destination(Destination.builder()
                        .toAddresses(notification.getUserEmail())
                        .build())
                .message(Message.builder()
                        .subject(Content.builder()
                                .charset("UTF-8")
                                .data(subject)
                                .build())
                        .body(Body.builder()
                                .html(Content.builder()
                                        .charset("UTF-8")
                                        .data(htmlBody)
                                        .build())
                                .build())
                        .build())
                .source(fromEmail)
                .build();

        SendEmailResponse response = sesClient.sendEmail(emailRequest);
        logger.log("SES MessageId: " + response.messageId());
    }
}