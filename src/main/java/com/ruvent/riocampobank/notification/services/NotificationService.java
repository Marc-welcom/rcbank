package com.ruvent.riocampobank.notification.services;

import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.notification.dtos.NotificationDTO;

public interface NotificationService {

    void sendEmail(NotificationDTO notificationDTO, User user);
}
