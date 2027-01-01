package io.github.lesmol.shared.mail.model;

import io.github.lesmol.shared.mail.enums.MailTemplate;
import lombok.Builder;
import lombok.NonNull;

import java.util.Map;

/**
 * One templated email to one recipient.
 *
 * @param to        the recipient's email address
 * @param subject   the subject line
 * @param template  the template to render
 * @param variables the values the template uses, keyed by the names listed on its
 *                  {@link MailTemplate} constant; must not be {@code null}
 */
@Builder
public record MailRequest(String to, String subject, MailTemplate template, @NonNull Map<String, Object> variables) {
}
