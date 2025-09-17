package co.com.crediya.notifications.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ApplicationNotification {
    private Long applicationId;
    private String userEmail;
    private String userName;
    private String status;
    private BigDecimal amount;
    private Integer term;
    private String timestamp;

    // Constructors, getters, setters
    public ApplicationNotification() {}

    // getters/setters...
}