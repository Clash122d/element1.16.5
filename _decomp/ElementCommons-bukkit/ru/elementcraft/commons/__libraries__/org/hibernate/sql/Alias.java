// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

public final class Alias
{
    private final int length;
    private final String suffix;
    
    public Alias(final int length, final String suffix) {
        this.length = ((suffix == null) ? length : (length - suffix.length()));
        this.suffix = suffix;
    }
    
    public Alias(final String suffix) {
        this.length = Integer.MAX_VALUE;
        this.suffix = suffix;
    }
    
    public String toAliasString(final String sqlIdentifier) {
        final char begin = sqlIdentifier.charAt(0);
        final int quoteType = "`\"[".indexOf(begin);
        final String unquoted = this.getUnquotedAliasString(sqlIdentifier, quoteType);
        if (quoteType >= 0) {
            final char endQuote = "`\"]".charAt(quoteType);
            return begin + unquoted + endQuote;
        }
        return unquoted;
    }
    
    public String toUnquotedAliasString(final String sqlIdentifier) {
        return this.getUnquotedAliasString(sqlIdentifier);
    }
    
    private String getUnquotedAliasString(final String sqlIdentifier) {
        final char begin = sqlIdentifier.charAt(0);
        final int quoteType = "`\"[".indexOf(begin);
        return this.getUnquotedAliasString(sqlIdentifier, quoteType);
    }
    
    private String getUnquotedAliasString(final String sqlIdentifier, final int quoteType) {
        String unquoted = sqlIdentifier;
        if (quoteType >= 0) {
            unquoted = unquoted.substring(1, unquoted.length() - 1);
        }
        if (unquoted.length() > this.length) {
            unquoted = unquoted.substring(0, this.length);
        }
        return (this.suffix == null) ? unquoted : (unquoted + this.suffix);
    }
    
    public String[] toUnquotedAliasStrings(final String[] sqlIdentifiers) {
        final String[] aliases = new String[sqlIdentifiers.length];
        for (int i = 0; i < sqlIdentifiers.length; ++i) {
            aliases[i] = this.toUnquotedAliasString(sqlIdentifiers[i]);
        }
        return aliases;
    }
    
    public String[] toAliasStrings(final String[] sqlIdentifiers) {
        final String[] aliases = new String[sqlIdentifiers.length];
        for (int i = 0; i < sqlIdentifiers.length; ++i) {
            aliases[i] = this.toAliasString(sqlIdentifiers[i]);
        }
        return aliases;
    }
}
