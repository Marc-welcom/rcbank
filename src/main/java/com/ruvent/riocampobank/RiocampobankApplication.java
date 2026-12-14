package com.ruvent.riocampobank;

import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.enums.NotificationType;
import com.ruvent.riocampobank.notification.dtos.NotificationDTO;
import com.ruvent.riocampobank.notification.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@RequiredArgsConstructor
public class RiocampobankApplication {

	private final NotificationService notificationService;

	public static void main(String[] args) {
		SpringApplication.run(RiocampobankApplication.class, args);
	}

//	@Bean // this was put to test email sender function
//	CommandLineRunner runner(){
//		return args -> {
//			NotificationDTO notificationDTO = NotificationDTO.builder()
//					.recipient("marc.welcom@gmail.com")
//					.subject("Hello testing email")
//					.body("Hey, this is just a testing email 🤗 ")
//					.notificationType(NotificationType.EMAIL)
//					.build();
//
//			notificationService.sendEmail(notificationDTO, new User());
//		};
//	}
}


