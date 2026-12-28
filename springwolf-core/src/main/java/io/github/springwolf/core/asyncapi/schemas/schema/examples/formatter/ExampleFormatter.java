// SPDX-License-Identifier: Apache-2.0
package io.github.springwolf.core.asyncapi.schemas.schema.examples.formatter;

import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ExampleFormatter {
    private static final SimpleDateFormat ISO_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static Object processExampleObject(Object example) {
        if (example instanceof Date exampleDate) {
            return ISO_DATE_FORMAT.format(exampleDate);
        } else if (example instanceof OffsetDateTime exampleOffsetDateTime) {
            return DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(exampleOffsetDateTime);
        } else {
            return example;
        }
    }

    public static Object processEnumExample(Object example) {
        if (example instanceof Enum<?> enumValue) {
            return enumValue.name();
        }
        if (example instanceof String stringValue) {
            if (stringValue.length() >= 2 && stringValue.startsWith("\"") && stringValue.endsWith("\"")) {
                return stringValue.substring(1, stringValue.length() - 1);
            }
            int lastDot = stringValue.lastIndexOf('.');
            int openingParenthesis = stringValue.indexOf('(', lastDot + 1);
            if (lastDot > 0 && openingParenthesis > lastDot + 1 && stringValue.endsWith(")")) {
                return stringValue.substring(lastDot + 1, openingParenthesis);
            }
        }
        return processExampleObject(example);
    }
}
