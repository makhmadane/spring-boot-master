package sn.master1.springboot.ressource;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.master1.springboot.dto.EmailRequest;
import sn.master1.springboot.service.NotificationInterfaceImpl;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/notification")
@Slf4j
public class NotificationRessource {

    private final NotificationInterfaceImpl notificationInterface;

    @Operation(summary = "Send simple notification")
    @PostMapping
    public void sendSimpleMessage(@Valid @RequestBody EmailRequest emailRequest) {
        log.info("Start send simple notification {}", emailRequest.getTo());
        notificationInterface.sendSimpleMessage(emailRequest.getTo(),  emailRequest.getSubject(), emailRequest.getBody(), emailRequest.getAttachment());
        log.info("End send simple notification {}", emailRequest.getTo());
    }
}
