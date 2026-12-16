// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

@FunctionalInterface
public interface SqlAppender extends Appendable
{
    public static final String NO_SEPARATOR = "";
    public static final String COMMA_SEPARATOR = ",";
    public static final char COMMA_SEPARATOR_CHAR = ',';
    public static final char WHITESPACE = ' ';
    public static final char OPEN_PARENTHESIS = '(';
    public static final char CLOSE_PARENTHESIS = ')';
    public static final char PARAM_MARKER = '?';
    public static final String NULL_KEYWORD = "null";
    
    void appendSql(final String p0);
    
    default void appendSql(final char fragment) {
        this.appendSql(Character.toString(fragment));
    }
    
    default void appendSql(final int value) {
        this.appendSql(Integer.toString(value));
    }
    
    default void appendSql(final long value) {
        this.appendSql(Long.toString(value));
    }
    
    default void appendSql(final boolean value) {
        this.appendSql(String.valueOf(value));
    }
    
    default Appendable append(final CharSequence csq) {
        this.appendSql(csq.toString());
        return this;
    }
    
    default Appendable append(final CharSequence csq, final int start, final int end) {
        this.appendSql(csq.toString().substring(start, end));
        return this;
    }
    
    default Appendable append(final char c) {
        this.appendSql(Character.toString(c));
        return this;
    }
}
