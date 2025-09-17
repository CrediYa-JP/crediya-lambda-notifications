package co.com.crediya.notifications;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import co.com.crediya.notifications.model.ApplicationNotification;
import co.com.crediya.notifications.service.EmailService;

public class NotificationHandler implements RequestHandler<SQSEvent, String> {

    private final EmailService emailService;
    private final ObjectMapper objectMapper;

    public NotificationHandler() {
        this.emailService = new EmailService();
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public String handleRequest(SQSEvent input, Context context) {
        LambdaLogger logger = context.getLogger();

        for (SQSEvent.SQSMessage message : input.getRecords()) {
            try {
                processMessage(message, logger);
            } catch (Exception e) {
                logger.log("ERROR processing message: " + e.getMessage());
                throw new RuntimeException("Failed to process notification", e);
            }
        }

        return "Processed " + input.getRecords().size() + " messages";
    }

    private void processMessage(SQSEvent.SQSMessage message, LambdaLogger logger) throws Exception {
        String messageBody = message.getBody();
        logger.log("Processing: " + messageBody);

        ApplicationNotification notification = objectMapper.readValue(messageBody, ApplicationNotification.class);

        emailService.sendStatusNotification(notification, logger);

        logger.log("Email sent for application: " + notification.getApplicationId());
    }
}