// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class Identifier implements Comparable<Identifier>
{
    private final String text;
    private final boolean isQuoted;
    
    public static Identifier toIdentifier(final String text) {
        return toIdentifier(text, false);
    }
    
    public static Identifier toIdentifier(final String text, final boolean quote) {
        return toIdentifier(text, quote, true);
    }
    
    public static Identifier toIdentifier(final String text, boolean quote, final boolean quoteOnNonIdentifierChar) {
        if (StringHelper.isEmpty(text)) {
            return null;
        }
        int start;
        int end;
        for (start = 0, end = text.length(); start < end; ++start) {
            if (!Character.isWhitespace(text.charAt(start))) {
                break;
            }
        }
        while (start < end && Character.isWhitespace(text.charAt(end - 1))) {
            --end;
        }
        if (isQuoted(text, start, end)) {
            ++start;
            --end;
            quote = true;
        }
        else if (quoteOnNonIdentifierChar && !quote) {
            char c = text.charAt(start);
            if (!Character.isLetter(c) && c != '_') {
                quote = true;
            }
            else {
                for (int i = start + 1; i < end; ++i) {
                    c = text.charAt(i);
                    if (!Character.isLetterOrDigit(c) && c != '_') {
                        quote = true;
                        break;
                    }
                }
            }
        }
        return new Identifier(text.substring(start, end), quote);
    }
    
    public static boolean isQuoted(final String name) {
        return isQuoted(name, 0, name.length());
    }
    
    public static boolean isQuoted(final String name, final int start, final int end) {
        if (start + 2 < end) {
            switch (name.charAt(start)) {
                case '`': {
                    return name.charAt(end - 1) == '`';
                }
                case '[': {
                    return name.charAt(end - 1) == ']';
                }
                case '\"': {
                    return name.charAt(end - 1) == '\"';
                }
            }
        }
        return false;
    }
    
    public static String unQuote(final String name) {
        assert isQuoted(name);
        return name.substring(1, name.length() - 1);
    }
    
    public Identifier(final String text, final boolean quoted) {
        if (StringHelper.isEmpty(text)) {
            throw new IllegalIdentifierException("Identifier text cannot be null");
        }
        if (isQuoted(text)) {
            throw new IllegalIdentifierException("Identifier text should not contain quote markers (` or \")");
        }
        this.text = text;
        this.isQuoted = quoted;
    }
    
    protected Identifier(final String text) {
        this.text = text;
        this.isQuoted = false;
    }
    
    public String getText() {
        return this.text;
    }
    
    public boolean isQuoted() {
        return this.isQuoted;
    }
    
    public String render(final Dialect dialect) {
        return this.isQuoted ? dialect.toQuotedIdentifier(this.getText()) : this.getText();
    }
    
    public String render() {
        return this.isQuoted ? ("`" + this.getText()) : this.getText();
    }
    
    public String getCanonicalName() {
        return this.isQuoted ? this.text : this.text.toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.render();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof Identifier)) {
            return false;
        }
        final Identifier that = (Identifier)o;
        return this.getCanonicalName().equals(that.getCanonicalName());
    }
    
    public boolean matches(final String name) {
        return this.isQuoted() ? this.text.equals(name) : this.text.equalsIgnoreCase(name);
    }
    
    @Override
    public int hashCode() {
        return this.isQuoted ? this.text.hashCode() : this.text.toLowerCase(Locale.ENGLISH).hashCode();
    }
    
    public static boolean areEqual(final Identifier id1, final Identifier id2) {
        if (id1 == null) {
            return id2 == null;
        }
        return id1.equals(id2);
    }
    
    public static Identifier quote(final Identifier identifier) {
        return identifier.isQuoted() ? identifier : toIdentifier(identifier.getText(), true);
    }
    
    @Override
    public int compareTo(final Identifier o) {
        return this.getCanonicalName().compareTo(o.getCanonicalName());
    }
}
