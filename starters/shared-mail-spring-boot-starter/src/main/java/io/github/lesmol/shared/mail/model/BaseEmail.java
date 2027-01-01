package io.github.lesmol.shared.mail.model;

import lombok.*;

import java.util.List;

/**
 * Fields common to every type of email. It can't be created directly: extend it to add a
 * new type, and annotate that class with {@code @SuperBuilder} so its builder includes
 * these fields.
 */
@Getter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public abstract class BaseEmail {
    /** The email addresses to send to. */
    @NonNull
    protected List<String> recipients;
}
