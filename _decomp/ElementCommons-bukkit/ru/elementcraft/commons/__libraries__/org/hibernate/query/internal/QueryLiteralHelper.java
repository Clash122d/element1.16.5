// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

public class QueryLiteralHelper
{
    private QueryLiteralHelper() {
    }
    
    public static String toStringLiteral(final String value) {
        final StringBuilder sb = new StringBuilder(value.length() + 2);
        appendStringLiteral(sb, value);
        return sb.toString();
    }
    
    public static void appendStringLiteral(final StringBuilder sb, final String value) {
        sb.append('\'');
        for (int i = 0; i < value.length(); ++i) {
            final char c = value.charAt(i);
            if (c == '\'') {
                sb.append('\'');
            }
            sb.append(c);
        }
        sb.append('\'');
    }
}
