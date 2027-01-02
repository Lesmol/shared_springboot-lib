package io.github.lesmol.shared.mail;

import io.github.lesmol.shared.mail.service.MailService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.thymeleaf.TemplateEngine;
import software.amazon.awssdk.services.sesv2.SesV2Client;

/**
 * Sets up {@link MailService} in applications that set {@code shared.mail.enabled=true}.
 * It is off by default.
 *
 * <p>An application can replace either bean by declaring its own of the same type.
 */
@AutoConfiguration
@ConditionalOnBooleanProperty(name = "shared.mail.enabled")
@EnableConfigurationProperties(MailProperties.class)
public class MailAutoConfiguration {

    /**
     * Creates an SES client that takes its region and credentials from the environment.
     * Startup fails if no AWS region can be found.
     */
    @Bean
    @ConditionalOnMissingBean
    SesV2Client sesV2Client() {
        return SesV2Client.create();
    }

    /** Creates the service that applications inject to send mail. */
    @Bean
    @ConditionalOnMissingBean
    MailService sharedMailService(MailProperties properties, SesV2Client sesV2Client, TemplateEngine templates) {
        return MailService.builder()
                .sesClient(sesV2Client)
                .mailProperties(properties)
                .templateEngine(templates)
                .build();
    }

}
