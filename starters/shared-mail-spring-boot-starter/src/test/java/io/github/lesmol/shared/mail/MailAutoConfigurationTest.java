package io.github.lesmol.shared.mail;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

import io.github.lesmol.shared.mail.service.MailService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.context.annotation.ImportCandidates;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.thymeleaf.autoconfigure.ThymeleafAutoConfiguration;
import software.amazon.awssdk.services.sesv2.SesV2Client;

class MailAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(
                    MailAutoConfiguration.class, ThymeleafAutoConfiguration.class))
            .withBean(SesV2Client.class, () -> mock(SesV2Client.class))
            .withPropertyValues("shared.mail.enabled=true", "shared.mail.from-address=news@example.com");

    @Test
    void isRegisteredSoThatApplicationsLoadIt() {
        assertThat(ImportCandidates.load(AutoConfiguration.class, getClass().getClassLoader()))
                .contains(MailAutoConfiguration.class.getName());
    }

    @Test
    void providesTheMailService() {
        runner.run(context -> assertThat(context).hasSingleBean(MailService.class));
    }

    @Test
    void bindsTheFromAddress() {
        runner.run(context ->
                assertThat(context.getBean(MailProperties.class).fromAddress()).isEqualTo("news@example.com"));
    }

    @Test
    void failsAtStartupWithoutAFromAddress() {
        runner.withPropertyValues("shared.mail.from-address=").run(context ->
                assertThat(context).getFailure().rootCause().hasMessageContaining("fromAddress"));
    }

    @Test
    void isOffByDefault() {
        new ApplicationContextRunner()
                .withConfiguration(AutoConfigurations.of(
                        MailAutoConfiguration.class, ThymeleafAutoConfiguration.class))
                .run(context -> assertThat(context).hasNotFailed().doesNotHaveBean(MailService.class));
    }

    @Test
    void canBeSwitchedOff() {
        runner.withPropertyValues("shared.mail.enabled=false").run(context ->
                assertThat(context).doesNotHaveBean(MailService.class));
    }
}
