package com.ruvent.riocampobank.notification.repo;

import com.ruvent.riocampobank.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationRepo extends JpaRepository<Notification, Long> {

}
