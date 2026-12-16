// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.postgresql;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.SqlStatementBuilder;

public class PostgreSQLSqlStatementBuilder extends SqlStatementBuilder
{
    static final String DOLLAR_QUOTE_REGEX = "\\$[A-Za-z0-9_]*\\$.*";
    
    @Override
    protected String extractAlternateOpenQuote(final String token) {
        final Matcher matcher = Pattern.compile("\\$[A-Za-z0-9_]*\\$.*").matcher(token);
        if (matcher.find()) {
            return token.substring(matcher.start(), matcher.end());
        }
        return null;
    }
}
