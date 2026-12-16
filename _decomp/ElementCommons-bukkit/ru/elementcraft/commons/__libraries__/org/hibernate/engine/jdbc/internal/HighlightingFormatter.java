// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.AnsiSqlKeywords;
import java.util.Locale;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Set;

public final class HighlightingFormatter implements Formatter
{
    private static final Set<String> KEYWORDS_LOWERCASED;
    public static final Formatter INSTANCE;
    private static final String SYMBOLS_AND_WS = "=><!+-*/()',.|&`\"? \n\r\f\t";
    private final String keywordEscape;
    private final String stringEscape;
    private final String quotedEscape;
    private final String normalEscape;
    
    private static String escape(final String code) {
        return "\u001b[" + code;
    }
    
    public HighlightingFormatter(final String keywordCode, final String stringCode, final String quotedCode) {
        this.keywordEscape = escape(keywordCode);
        this.stringEscape = escape(stringCode);
        this.quotedEscape = escape(quotedCode);
        this.normalEscape = escape("0");
    }
    
    @Override
    public String format(final String sql) {
        if (StringHelper.isEmpty(sql)) {
            return sql;
        }
        final StringBuilder result = new StringBuilder();
        boolean inString = false;
        boolean inQuoted = false;
        final StringTokenizer tokenizer = new StringTokenizer(sql, "=><!+-*/()',.|&`\"? \n\r\f\t", true);
        while (tokenizer.hasMoreTokens()) {
            final String nextToken;
            final String token = nextToken = tokenizer.nextToken();
            switch (nextToken) {
                case "\"":
                case "`": {
                    if (inString) {
                        result.append(token);
                        continue;
                    }
                    if (inQuoted) {
                        inQuoted = false;
                        result.append(token).append(this.normalEscape);
                        continue;
                    }
                    inQuoted = true;
                    result.append(this.quotedEscape).append(token);
                    continue;
                }
                case "'": {
                    if (inQuoted) {
                        result.append('\'');
                        continue;
                    }
                    if (inString) {
                        inString = false;
                        result.append('\'').append(this.normalEscape);
                        continue;
                    }
                    inString = true;
                    result.append(this.stringEscape).append('\'');
                    continue;
                }
                default: {
                    if (!inQuoted && HighlightingFormatter.KEYWORDS_LOWERCASED.contains(token.toLowerCase(Locale.ROOT))) {
                        result.append(this.keywordEscape).append(token).append(this.normalEscape);
                        continue;
                    }
                    result.append(token);
                    continue;
                }
            }
        }
        return result.toString();
    }
    
    static {
        (KEYWORDS_LOWERCASED = new HashSet<String>(new AnsiSqlKeywords().sql2003())).addAll(Arrays.asList("key", "sequence", "cascade", "increment", "boolean", "offset", "next", "returning"));
        INSTANCE = new HighlightingFormatter("34", "36", "32");
    }
}
