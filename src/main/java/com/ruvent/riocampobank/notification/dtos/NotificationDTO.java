package com.ruvent.riocampobank.notification.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.enums.NotificationType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationDTO {

    private Long id;

    private String subject;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    private String body;

    @Enumerated(EnumType.STRING)
    private NotificationType notificationType; // EMAIL, SMS, PUSH

    private LocalDateTime createdAt;

    // For values/ variables to be passed into email template to send
    private String templateName;

    private Map<String, Object> templateVariables;
}
