// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.parser;

import net.kyori.adventure.text.minimessage.ParseException;

public class ParsingException extends ParseException
{
    private static final long serialVersionUID = 2507190809441787201L;
    private String message;
    private final int column;
    
    public ParsingException(final String message, final int column) {
        super(message);
        this.message = message;
        this.column = column;
    }
    
    @Override
    public String getMessage() {
        return this.message;
    }
    
    public void message(final String message) {
        this.message = message;
    }
    
    public int column() {
        return this.column;
    }
}
