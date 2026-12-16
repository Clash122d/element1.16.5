// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder.auto.name;

import java.util.regex.Matcher;
import java.lang.reflect.Field;
import java.util.regex.Pattern;
import org.by1337.blib.chat.placeholder.auto.PlaceholderNameFactory;

public class CamelCaseToSnakeCaseNameFactory implements PlaceholderNameFactory
{
    public static final CamelCaseToSnakeCaseNameFactory INSTANCE;
    private static final Pattern PATTERN;
    
    @Override
    public String toName(final Field field) {
        final String fieldName = field.getName();
        final StringBuilder snakeCaseName = new StringBuilder();
        final Matcher matcher = CamelCaseToSnakeCaseNameFactory.PATTERN.matcher(fieldName);
        while (matcher.find()) {
            matcher.appendReplacement(snakeCaseName, matcher.group(1) + "_" + matcher.group(2).toLowerCase());
        }
        matcher.appendTail(snakeCaseName);
        return snakeCaseName.toString().toLowerCase();
    }
    
    static {
        INSTANCE = new CamelCaseToSnakeCaseNameFactory();
        PATTERN = Pattern.compile("([a-z0-9])([A-Z])");
    }
}
