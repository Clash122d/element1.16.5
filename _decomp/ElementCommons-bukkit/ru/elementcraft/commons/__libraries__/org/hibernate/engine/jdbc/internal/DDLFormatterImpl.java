// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import java.util.StringTokenizer;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Set;

public class DDLFormatterImpl implements Formatter
{
    private static final String INITIAL_LINE;
    private static final String OTHER_LINES;
    public static final DDLFormatterImpl INSTANCE;
    private static final Set<String> BREAKS;
    private static final Set<String> QUOTES;
    
    @Override
    public String format(final String sql) {
        if (StringHelper.isEmpty(sql)) {
            return sql;
        }
        final String lowerCaseSql = sql.toLowerCase(Locale.ROOT);
        if (lowerCaseSql.startsWith("create table")) {
            return this.formatCreateTable(sql);
        }
        if (lowerCaseSql.startsWith("create index") || lowerCaseSql.startsWith("create unique")) {
            return this.formatAlterTable(sql);
        }
        if (lowerCaseSql.startsWith("create")) {
            return DDLFormatterImpl.INITIAL_LINE + sql;
        }
        if (lowerCaseSql.startsWith("alter table")) {
            return this.formatAlterTable(sql);
        }
        if (lowerCaseSql.startsWith("comment on")) {
            return this.formatCommentOn(sql);
        }
        return DDLFormatterImpl.INITIAL_LINE + sql;
    }
    
    private String formatCommentOn(final String sql) {
        final StringBuilder result = new StringBuilder(60).append(DDLFormatterImpl.INITIAL_LINE);
        final StringTokenizer tokens = new StringTokenizer(sql, " '[]\"", true);
        boolean quoted = false;
        while (tokens.hasMoreTokens()) {
            final String token = tokens.nextToken();
            result.append(token);
            if (isQuote(token)) {
                quoted = !quoted;
            }
            else {
                if (quoted || !"is".equals(token)) {
                    continue;
                }
                result.append(DDLFormatterImpl.OTHER_LINES);
            }
        }
        return result.toString();
    }
    
    private String formatAlterTable(final String sql) {
        final StringBuilder result = new StringBuilder(60).append(DDLFormatterImpl.INITIAL_LINE);
        final StringTokenizer tokens = new StringTokenizer(sql, " (,)'[]\"", true);
        boolean first = true;
        boolean quoted = false;
        while (tokens.hasMoreTokens()) {
            final String token = tokens.nextToken();
            if (isQuote(token)) {
                quoted = !quoted;
            }
            else if (!quoted && !first && isBreak(token)) {
                result.append(DDLFormatterImpl.OTHER_LINES);
            }
            result.append(token);
            first = false;
        }
        return result.toString();
    }
    
    private String formatCreateTable(final String sql) {
        final StringBuilder result = new StringBuilder(60).append(DDLFormatterImpl.INITIAL_LINE);
        final StringTokenizer tokens = new StringTokenizer(sql, "(,)'[]\"", true);
        int depth = 0;
        boolean quoted = false;
        while (tokens.hasMoreTokens()) {
            final String token = tokens.nextToken();
            if (isQuote(token)) {
                quoted = !quoted;
                result.append(token);
            }
            else if (quoted) {
                result.append(token);
            }
            else {
                if (")".equals(token) && --depth == 0) {
                    result.append(DDLFormatterImpl.INITIAL_LINE);
                }
                result.append(token);
                if (",".equals(token) && depth == 1) {
                    result.append(DDLFormatterImpl.OTHER_LINES);
                }
                if (!"(".equals(token) || ++depth != 1) {
                    continue;
                }
                result.append(DDLFormatterImpl.OTHER_LINES).append(' ');
            }
        }
        return result.toString();
    }
    
    private static boolean isBreak(final String token) {
        return DDLFormatterImpl.BREAKS.contains(token);
    }
    
    private static boolean isQuote(final String token) {
        return DDLFormatterImpl.QUOTES.contains(token);
    }
    
    static {
        INITIAL_LINE = System.lineSeparator() + "    ";
        OTHER_LINES = System.lineSeparator() + "       ";
        INSTANCE = new DDLFormatterImpl();
        BREAKS = Set.of("drop", "alter", "modify", "add", "references", "foreign", "on");
        QUOTES = Set.of("\"", "`", "]", "[", "'");
    }
}
