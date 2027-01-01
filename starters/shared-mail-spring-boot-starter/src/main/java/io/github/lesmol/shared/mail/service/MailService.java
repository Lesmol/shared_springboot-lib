package io.github.lesmol.shared.mail.service;

import io.github.lesmol.shared.mail.MailProperties;
import io.github.lesmol.shared.mail.enums.MailTemplate;
import io.github.lesmol.shared.mail.exception.SendEmailException;
import io.github.lesmol.shared.mail.model.MailRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import software.amazon.awssdk.services.sesv2.SesV2Client;
import software.amazon.awssdk.services.sesv2.model.SendEmailRequest;

/** Renders a {@link MailTemplate} and sends it as HTML email through Amazon SES. */
@Builder
@AllArgsConstructor
public class MailService {
    private final SesV2Client sesClient;
    private final MailProperties mailProperties;
    private final TemplateEngine templateEngine;

    /**
     * Renders the requested template and sends it to one recipient.
     *
     * @param request the recipient, subject, template and its variables
     * @throws SendEmailException if the template can't be rendered or SES rejects the email;
     *                            the cause holds the original error
     */
    public void sendTemplateEmail(MailRequest request) throws SendEmailException {
        Context context = new Context();

        context.setVariables(request.variables());

        try {
            String htmlBody = templateEngine.process(request.template().getValue(), context);

            SendEmailRequest sendEmailRequest = SendEmailRequest.builder()
                    .fromEmailAddress(mailProperties.fromAddress())
                    .destination(d -> d.toAddresses(request.to()))
                    .content(c -> c.simple(m -> m
                            .subject(s -> s.data(request.subject()).charset("UTF-8"))
                            .body(b -> b.html(h -> h.data(htmlBody).charset("UTF-8")))
                    ))
                    .build();

            sesClient.sendEmail(sendEmailRequest);
        } catch (Exception e) {
            throw new SendEmailException("Failed to process template or send email to " + request.to(), e);
        }
    }
}
