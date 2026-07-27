package com.matlasystems.chat.common.validation;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.matlasystems.chat.common.constants.RegexConstants;
import com.matlasystems.chat.common.exceptions.ValidationException;
import com.matlasystems.chat.common.util.StringUtil;

/**
 * Utility class for validating email addresses.
 *
 * <p>This validator uses the application's standard email regular expression
 * defined in {@link RegexConstants}. It provides methods for validating an
 * email address with or without throwing an exception.</p>
 */
public final class EmailValidator {

    /**
     * Validation message used when the email address is missing.
     */
    private static final String REQUIRED_MESSAGE =
            "Email address is required.";

    /**
     * Validation message used when the email address format is invalid.
     */
    private static final String INVALID_MESSAGE =
            "Invalid email address.";

    /**
     * Compiled email validation pattern.
     */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(RegexConstants.EMAIL);

    /**
     * Prevent instantiation.
     *
     * @throws UnsupportedOperationException always
     */
    private EmailValidator() {
        throw new UnsupportedOperationException(
                "EmailValidator is a utility class and cannot be instantiated.");
    }

    /**
     * Validates an email address.
     *
     * @param email the email address to validate
     * @throws ValidationException if the email is null, blank, or invalid
     */
    public static void validate(final String email) {

        if (StringUtil.isNullOrBlank(email)) {
            throw new ValidationException(REQUIRED_MESSAGE);
        }

        if (!isValid(email)) {
            throw new ValidationException(INVALID_MESSAGE);
        }
    }

    /**
     * Determines whether an email address is valid.
     *
     * <p>This method never throws an exception.</p>
     *
     * @param email the email address to validate
     * @return {@code true} if the email is valid; otherwise {@code false}
     */
    public static boolean isValid(final String email) {

        if (StringUtil.isNullOrBlank(email)) {
            return false;
        }

        final Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }
}