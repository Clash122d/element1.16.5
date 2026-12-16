// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.parser;

public enum TokenType
{
    OPEN_TAG_START("<"), 
    CLOSE_TAG_START("</"), 
    TAG_END(">"), 
    ESCAPED_OPEN_TAG_START("<"), 
    ESCAPED_CLOSE_TAG_START("</"), 
    PARAM_SEPARATOR(":"), 
    SINGLE_QUOTE_START("'"), 
    SINGLE_QUOTE_END("'"), 
    DOUBLE_QUOTE_START("\""), 
    DOUBLE_QUOTE_END("\""), 
    STRING(""), 
    NAME("");
    
    private final String value;
    
    private TokenType(final String value) {
        this.value = value;
    }
    
    public String value() {
        return this.value;
    }
}
