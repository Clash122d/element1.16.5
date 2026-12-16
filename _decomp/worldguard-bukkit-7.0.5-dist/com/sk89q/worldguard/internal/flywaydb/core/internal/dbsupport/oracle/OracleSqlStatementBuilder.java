// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.oracle;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Delimiter;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.SqlStatementBuilder;

public class OracleSqlStatementBuilder extends SqlStatementBuilder
{
    private static final Delimiter PLSQL_DELIMITER;
    private String statementStart;
    
    public OracleSqlStatementBuilder() {
        this.statementStart = "";
    }
    
    @Override
    protected Delimiter changeDelimiterIfNecessary(final String line, final Delimiter delimiter) {
        if (line.matches("DECLARE|DECLARE\\s.*") || line.matches("BEGIN|BEGIN\\s.*")) {
            return OracleSqlStatementBuilder.PLSQL_DELIMITER;
        }
        if (StringUtils.countOccurrencesOf(this.statementStart, " ") < 4) {
            this.statementStart += line;
            this.statementStart += " ";
            this.statementStart = this.statementStart.replaceAll("\\s+", " ");
        }
        if (this.statementStart.startsWith("CREATE FUNCTION") || this.statementStart.startsWith("CREATE PROCEDURE") || this.statementStart.startsWith("CREATE PACKAGE") || this.statementStart.startsWith("CREATE TYPE") || this.statementStart.startsWith("CREATE TRIGGER") || this.statementStart.startsWith("CREATE OR REPLACE FUNCTION") || this.statementStart.startsWith("CREATE OR REPLACE PROCEDURE") || this.statementStart.startsWith("CREATE OR REPLACE PACKAGE") || this.statementStart.startsWith("CREATE OR REPLACE TYPE") || this.statementStart.startsWith("CREATE OR REPLACE TRIGGER")) {
            return OracleSqlStatementBuilder.PLSQL_DELIMITER;
        }
        return delimiter;
    }
    
    @Override
    protected String removeCharsetCasting(final String token) {
        if (token.startsWith("N'")) {
            return token.substring(1);
        }
        return token;
    }
    
    @Override
    protected String simplifyLine(final String line) {
        final String simplifiedQQuotes = StringUtils.replaceAll(StringUtils.replaceAll(line, "q'(", "q'["), ")'", "]'");
        return super.simplifyLine(simplifiedQQuotes);
    }
    
    @Override
    protected String extractAlternateOpenQuote(final String token) {
        if (token.startsWith("Q'") && token.length() >= 3) {
            return token.substring(0, 3);
        }
        return null;
    }
    
    @Override
    protected String computeAlternateCloseQuote(final String openQuote) {
        final char specialChar = openQuote.charAt(2);
        switch (specialChar) {
            case '[': {
                return "]'";
            }
            case '(': {
                return ")'";
            }
            case '{': {
                return "}'";
            }
            case '<': {
                return ">'";
            }
            default: {
                return specialChar + "'";
            }
        }
    }
    
    static {
        PLSQL_DELIMITER = new Delimiter("/", true);
    }
}
