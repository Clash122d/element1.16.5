// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

public enum FormatStyle
{
    BASIC("basic", (Formatter)new BasicFormatterImpl()), 
    DDL("ddl", (Formatter)DDLFormatterImpl.INSTANCE), 
    HIGHLIGHT("highlight", HighlightingFormatter.INSTANCE), 
    NONE("none", (Formatter)NoFormatImpl.INSTANCE);
    
    private final String name;
    private final Formatter formatter;
    
    private FormatStyle(final String name, final Formatter formatter) {
        this.name = name;
        this.formatter = formatter;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Formatter getFormatter() {
        return this.formatter;
    }
    
    private static class NoFormatImpl implements Formatter
    {
        public static final NoFormatImpl INSTANCE;
        
        @Override
        public String format(final String source) {
            return source;
        }
        
        static {
            INSTANCE = new NoFormatImpl();
        }
    }
}
