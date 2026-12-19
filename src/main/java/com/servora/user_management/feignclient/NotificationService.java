package com.servora.user_management.feignclient;

import com.servora.core_service.dto.request.EmailRequest;
import com.servora.user_management.config.FeignClientConfig;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(url="${services.notification.url}",name = "notificationService", configuration = FeignClientConfig.class)
public interface NotificationService {

    String BASE_PATH_V1="/api/v1/email";

    @PostMapping(BASE_PATH_V1+"/sendEmail")
    void sendEmail(@RequestBody @Valid EmailRequest emailRequest);
}
