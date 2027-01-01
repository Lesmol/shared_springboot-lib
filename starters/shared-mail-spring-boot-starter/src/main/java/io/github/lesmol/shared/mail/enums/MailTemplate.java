package io.github.lesmol.shared.mail.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * The email templates included in this starter. Each one needs a matching HTML file in
 * {@code src/main/resources/templates}.
 */
@Getter
@AllArgsConstructor
public enum MailTemplate {
    /** Stock prices and an exchange rate. Expects {@code title}, {@code stocks} and {@code forex}. */
    MARKET_REPORT("market-report");

    /** The template's file name, without {@code .html}. */
    private final String value;
}
