// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.List;
import java.util.Collection;
import java.util.HashSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;

public final class CommaSeparatedStringHelper
{
    private static final Pattern COMMA_SEPARATED_PATTERN;
    
    private CommaSeparatedStringHelper() {
    }
    
    public static Set<String> split(final String values) {
        if (values == null || values.isEmpty()) {
            return Collections.emptySet();
        }
        return CommaSeparatedStringHelper.COMMA_SEPARATED_PATTERN.splitAsStream(values).collect((Collector<? super String, ?, Set<String>>)Collectors.toSet());
    }
    
    public static Set<String> splitAndCombine(final Set<String> x, final String values) {
        if (x.isEmpty() && (values == null || values.isEmpty())) {
            return Collections.emptySet();
        }
        final HashSet<String> set = new HashSet<String>(x);
        if (values != null && !values.isEmpty()) {
            Collections.addAll(set, CommaSeparatedStringHelper.COMMA_SEPARATED_PATTERN.split(values));
        }
        return set;
    }
    
    public static List<String> parseCommaSeparatedString(final String incomingString) {
        if (StringHelper.isEmpty(incomingString)) {
            return Collections.emptyList();
        }
        return CommaSeparatedStringHelper.COMMA_SEPARATED_PATTERN.splitAsStream(incomingString).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
    
    static {
        COMMA_SEPARATED_PATTERN = Pattern.compile("\\s*,\\s*");
    }
}
