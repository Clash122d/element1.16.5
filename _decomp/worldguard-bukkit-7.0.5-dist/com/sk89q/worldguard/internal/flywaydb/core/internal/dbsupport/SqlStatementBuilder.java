// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;

public class SqlStatementBuilder
{
    private StringBuilder statement;
    private int lineNumber;
    private boolean empty;
    private boolean terminated;
    private boolean insideQuoteStringLiteral;
    private boolean insideAlternateQuoteStringLiteral;
    private String alternateQuote;
    private boolean insideMultiLineComment;
    private Delimiter delimiter;
    
    public SqlStatementBuilder() {
        this.statement = new StringBuilder();
        this.empty = true;
        this.insideQuoteStringLiteral = false;
        this.insideAlternateQuoteStringLiteral = false;
        this.insideMultiLineComment = false;
        this.delimiter = this.getDefaultDelimiter();
    }
    
    protected Delimiter getDefaultDelimiter() {
        return new Delimiter(";", false);
    }
    
    public void setLineNumber(final int lineNumber) {
        this.lineNumber = lineNumber;
    }
    
    public void setDelimiter(final Delimiter delimiter) {
        this.delimiter = delimiter;
    }
    
    public boolean isEmpty() {
        return this.empty;
    }
    
    public boolean isTerminated() {
        return this.terminated;
    }
    
    public SqlStatement getSqlStatement() {
        return new SqlStatement(this.lineNumber, this.statement.toString());
    }
    
    public Delimiter extractNewDelimiterFromLine(final String line) {
        return null;
    }
    
    public boolean isCommentDirective(final String line) {
        return false;
    }
    
    public boolean isSingleLineComment(final String line) {
        return line.startsWith("--");
    }
    
    public void addLine(final String line) {
        if (this.isEmpty()) {
            this.empty = false;
        }
        else {
            this.statement.append("\n");
        }
        final String lineSimplified = this.simplifyLine(line);
        if (this.endsWithOpenMultilineStringLiteral(lineSimplified)) {
            this.statement.append(line);
            return;
        }
        this.delimiter = this.changeDelimiterIfNecessary(lineSimplified, this.delimiter);
        this.statement.append(line);
        if (this.lineTerminatesStatement(lineSimplified, this.delimiter)) {
            this.statement = new StringBuilder(stripDelimiter(this.statement.toString(), this.delimiter));
            this.terminated = true;
        }
    }
    
    protected String simplifyLine(final String line) {
        return line.replaceAll("\\s+", " ").trim().toUpperCase();
    }
    
    protected Delimiter changeDelimiterIfNecessary(final String line, final Delimiter delimiter) {
        return delimiter;
    }
    
    private boolean lineTerminatesStatement(final String line, final Delimiter delimiter) {
        if (delimiter == null) {
            return false;
        }
        final String upperCaseDelimiter = delimiter.getDelimiter().toUpperCase();
        if (delimiter.isAloneOnLine()) {
            return line.equals(upperCaseDelimiter);
        }
        return line.endsWith(upperCaseDelimiter);
    }
    
    static String stripDelimiter(final String sql, final Delimiter delimiter) {
        final int lowerCaseIndex = sql.lastIndexOf(delimiter.getDelimiter().toLowerCase());
        final int upperCaseIndex = sql.lastIndexOf(delimiter.getDelimiter().toUpperCase());
        return sql.substring(0, Math.max(lowerCaseIndex, upperCaseIndex));
    }
    
    protected String extractAlternateOpenQuote(final String token) {
        return null;
    }
    
    protected String computeAlternateCloseQuote(final String openQuote) {
        return openQuote;
    }
    
    protected boolean endsWithOpenMultilineStringLiteral(final String line) {
        final String[] tokens = StringUtils.tokenizeToStringArray(line, " @<>;:=|(),+{}");
        final List<TokenType> delimitingTokens = this.extractStringLiteralDelimitingTokens(tokens);
        for (final TokenType delimitingToken : delimitingTokens) {
            if (!this.insideQuoteStringLiteral && !this.insideAlternateQuoteStringLiteral && TokenType.MULTI_LINE_COMMENT.equals(delimitingToken)) {
                this.insideMultiLineComment = !this.insideMultiLineComment;
            }
            if (!this.insideQuoteStringLiteral && !this.insideAlternateQuoteStringLiteral && !this.insideMultiLineComment && TokenType.SINGLE_LINE_COMMENT.equals(delimitingToken)) {
                return false;
            }
            if (!this.insideMultiLineComment && !this.insideQuoteStringLiteral && TokenType.ALTERNATE_QUOTE.equals(delimitingToken)) {
                this.insideAlternateQuoteStringLiteral = !this.insideAlternateQuoteStringLiteral;
            }
            if (this.insideMultiLineComment || this.insideAlternateQuoteStringLiteral || !TokenType.QUOTE.equals(delimitingToken)) {
                continue;
            }
            this.insideQuoteStringLiteral = !this.insideQuoteStringLiteral;
        }
        return this.insideQuoteStringLiteral || this.insideAlternateQuoteStringLiteral;
    }
    
    private List<TokenType> extractStringLiteralDelimitingTokens(final String[] tokens) {
        final List<TokenType> delimitingTokens = new ArrayList<TokenType>();
        for (final String token : tokens) {
            final String cleanToken = this.removeCharsetCasting(this.removeEscapedQuotes(token));
            Label_0343: {
                if (this.alternateQuote == null) {
                    final String alternateQuoteFromToken = this.extractAlternateOpenQuote(cleanToken);
                    if (alternateQuoteFromToken != null) {
                        final String closeQuote = this.computeAlternateCloseQuote(alternateQuoteFromToken);
                        if (cleanToken.length() >= alternateQuoteFromToken.length() + closeQuote.length() && cleanToken.startsWith(alternateQuoteFromToken) && cleanToken.endsWith(closeQuote)) {
                            break Label_0343;
                        }
                        this.alternateQuote = closeQuote;
                        delimitingTokens.add(TokenType.ALTERNATE_QUOTE);
                        if (cleanToken.startsWith("\"") && cleanToken.endsWith("'")) {
                            delimitingTokens.add(TokenType.QUOTE);
                        }
                        break Label_0343;
                    }
                }
                if (this.alternateQuote != null && cleanToken.endsWith(this.alternateQuote)) {
                    this.alternateQuote = null;
                    delimitingTokens.add(TokenType.ALTERNATE_QUOTE);
                }
                else if (cleanToken.length() < 2 || !cleanToken.startsWith("'") || !cleanToken.endsWith("'")) {
                    if (cleanToken.startsWith("'") || cleanToken.endsWith("'")) {
                        delimitingTokens.add(TokenType.QUOTE);
                    }
                    if (this.isSingleLineComment(cleanToken)) {
                        delimitingTokens.add(TokenType.SINGLE_LINE_COMMENT);
                    }
                    if (cleanToken.length() < 4 || !cleanToken.startsWith("/*") || !cleanToken.endsWith("*/")) {
                        if (cleanToken.startsWith("/*") || cleanToken.endsWith("*/")) {
                            delimitingTokens.add(TokenType.MULTI_LINE_COMMENT);
                        }
                    }
                }
            }
        }
        return delimitingTokens;
    }
    
    protected String removeEscapedQuotes(final String token) {
        return StringUtils.replaceAll(token, "''", "");
    }
    
    protected String removeCharsetCasting(final String token) {
        return token;
    }
    
    private enum TokenType
    {
        QUOTE, 
        ALTERNATE_QUOTE, 
        SINGLE_LINE_COMMENT, 
        MULTI_LINE_COMMENT;
    }
}
