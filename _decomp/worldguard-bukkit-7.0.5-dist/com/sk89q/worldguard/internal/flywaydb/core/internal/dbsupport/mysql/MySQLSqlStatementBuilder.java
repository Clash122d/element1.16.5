// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.mysql;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import java.util.regex.Pattern;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Delimiter;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.SqlStatementBuilder;

public class MySQLSqlStatementBuilder extends SqlStatementBuilder
{
    private static final String DELIMITER_KEYWORD = "DELIMITER";
    private final String[] charSets;
    boolean isInMultiLineCommentDirective;
    
    public MySQLSqlStatementBuilder() {
        this.charSets = new String[] { "ARMSCII8", "ASCII", "BIG5", "BINARY", "CP1250", "CP1251", "CP1256", "CP1257", "CP850", "CP852", "CP866", "CP932", "DEC8", "EUCJPMS", "EUCKR", "GB2312", "GBK", "GEOSTD8", "GREEK", "HEBREW", "HP8", "KEYBCS2", "KOI8R", "KOI8U", "LATIN1", "LATIN2", "LATIN5", "LATIN7", "MACCE", "MACROMAN", "SJIS", "SWE7", "TIS620", "UCS2", "UJIS", "UTF8" };
        this.isInMultiLineCommentDirective = false;
    }
    
    @Override
    public Delimiter extractNewDelimiterFromLine(final String line) {
        if (line.toUpperCase().startsWith("DELIMITER")) {
            return new Delimiter(line.substring("DELIMITER".length()).trim(), false);
        }
        return null;
    }
    
    @Override
    protected Delimiter changeDelimiterIfNecessary(final String line, final Delimiter delimiter) {
        if (line.toUpperCase().startsWith("DELIMITER")) {
            return new Delimiter(line.substring("DELIMITER".length()).trim(), false);
        }
        return delimiter;
    }
    
    @Override
    public boolean isCommentDirective(final String line) {
        if (line.matches("^" + Pattern.quote("/*!") + "\\d{5} .*" + Pattern.quote("*/") + "\\s*;?")) {
            return true;
        }
        if (this.isInMultiLineCommentDirective && line.matches(".*" + Pattern.quote("*/") + "\\s*;?")) {
            this.isInMultiLineCommentDirective = false;
            return true;
        }
        if (line.matches("^" + Pattern.quote("/*!") + "\\d{5} .*")) {
            return this.isInMultiLineCommentDirective = true;
        }
        return this.isInMultiLineCommentDirective;
    }
    
    @Override
    public boolean isSingleLineComment(final String line) {
        return line.startsWith("--") || line.startsWith("#");
    }
    
    @Override
    protected String removeEscapedQuotes(final String token) {
        final String noEscapedBackslashes = StringUtils.replaceAll(token, "\\\\", "");
        final String noBackslashEscapes = StringUtils.replaceAll(StringUtils.replaceAll(noEscapedBackslashes, "\\'", ""), "\\\"", "");
        return StringUtils.replaceAll(noBackslashEscapes, "''", "");
    }
    
    @Override
    protected String removeCharsetCasting(final String token) {
        if (token.startsWith("_")) {
            for (final String charSet : this.charSets) {
                final String cast = "_" + charSet;
                if (token.startsWith(cast)) {
                    return token.substring(cast.length());
                }
            }
        }
        return token;
    }
    
    @Override
    protected String extractAlternateOpenQuote(final String token) {
        if (token.startsWith("\"")) {
            return "\"";
        }
        if (token.startsWith("B'") && token.length() > 2) {
            return "B'";
        }
        if (token.startsWith("X'") && token.length() > 2) {
            return "X'";
        }
        return null;
    }
    
    @Override
    protected String computeAlternateCloseQuote(final String openQuote) {
        if ("B'".equals(openQuote) || "X'".equals(openQuote)) {
            return "'";
        }
        return openQuote;
    }
}
