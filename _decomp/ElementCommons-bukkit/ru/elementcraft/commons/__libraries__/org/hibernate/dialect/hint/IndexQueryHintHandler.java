// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.hint;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IndexQueryHintHandler implements QueryHintHandler
{
    public static final IndexQueryHintHandler INSTANCE;
    private static final Pattern QUERY_PATTERN;
    
    @Override
    public String addQueryHints(final String query, final String hints) {
        final Matcher matcher = IndexQueryHintHandler.QUERY_PATTERN.matcher(query);
        if (matcher.matches() && matcher.groupCount() > 1) {
            final String startToken = matcher.group(1);
            final String endToken = matcher.group(2);
            return startToken + " use index (" + hints + ") " + endToken;
        }
        return query;
    }
    
    static {
        INSTANCE = new IndexQueryHintHandler();
        QUERY_PATTERN = Pattern.compile("^\\s*(select\\b.+?\\bfrom\\b.+?)(\\b(where|join)\\b.+?)$");
    }
}
