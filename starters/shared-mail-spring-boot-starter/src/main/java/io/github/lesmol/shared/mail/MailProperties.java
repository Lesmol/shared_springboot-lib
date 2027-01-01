package io.github.lesmol.shared.mail;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Mail settings, read from {@code shared.mail.*}. Only used when
 * {@code shared.mail.enabled=true}, in which case startup fails if a required one is missing.
 *
 * @param fromAddress the address mail is sent from (required), which must be verified in Amazon SES
 */
@Validated
@ConfigurationProperties("shared.mail")
public record MailProperties(@NotBlank String fromAddress) {
}
