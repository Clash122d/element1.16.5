// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

public class StringBuilderSqlAppender implements SqlAppender
{
    protected final StringBuilder sb;
    
    public StringBuilderSqlAppender() {
        this(new StringBuilder());
    }
    
    public StringBuilderSqlAppender(final StringBuilder sb) {
        this.sb = sb;
    }
    
    public StringBuilder getStringBuilder() {
        return this.sb;
    }
    
    @Override
    public void appendSql(final String fragment) {
        this.append(fragment);
    }
    
    @Override
    public void appendSql(final char fragment) {
        this.append(fragment);
    }
    
    @Override
    public void appendSql(final int value) {
        this.sb.append(value);
    }
    
    @Override
    public void appendSql(final long value) {
        this.sb.append(value);
    }
    
    @Override
    public void appendSql(final boolean value) {
        this.sb.append(value);
    }
    
    @Override
    public Appendable append(final CharSequence csq) {
        this.sb.append(csq);
        return this;
    }
    
    @Override
    public Appendable append(final CharSequence csq, final int start, final int end) {
        this.sb.append(csq, start, end);
        return this;
    }
    
    @Override
    public Appendable append(final char c) {
        this.sb.append(c);
        return this;
    }
    
    @Override
    public String toString() {
        return this.sb.toString();
    }
}
