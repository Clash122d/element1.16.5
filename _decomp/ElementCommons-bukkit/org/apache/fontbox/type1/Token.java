// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.type1;

class Token
{
    static final Kind STRING;
    static final Kind NAME;
    static final Kind LITERAL;
    static final Kind REAL;
    static final Kind INTEGER;
    static final Kind START_ARRAY;
    static final Kind END_ARRAY;
    static final Kind START_PROC;
    static final Kind END_PROC;
    static final Kind CHARSTRING;
    static final Kind START_DICT;
    static final Kind END_DICT;
    private String text;
    private byte[] data;
    private final Kind kind;
    
    Token(final String text, final Kind type) {
        this.text = text;
        this.kind = type;
    }
    
    Token(final char character, final Kind type) {
        this.text = Character.toString(character);
        this.kind = type;
    }
    
    Token(final byte[] data, final Kind type) {
        this.data = data;
        this.kind = type;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Kind getKind() {
        return this.kind;
    }
    
    public int intValue() {
        return (int)Float.parseFloat(this.text);
    }
    
    public float floatValue() {
        return Float.parseFloat(this.text);
    }
    
    public boolean booleanValue() {
        return this.text.equals("true");
    }
    
    public byte[] getData() {
        return this.data;
    }
    
    @Override
    public String toString() {
        if (this.kind == Token.CHARSTRING) {
            return "Token[kind=CHARSTRING, data=" + this.data.length + " bytes]";
        }
        return "Token[kind=" + this.kind + ", text=" + this.text + "]";
    }
    
    static {
        STRING = Kind.STRING;
        NAME = Kind.NAME;
        LITERAL = Kind.LITERAL;
        REAL = Kind.REAL;
        INTEGER = Kind.INTEGER;
        START_ARRAY = Kind.START_ARRAY;
        END_ARRAY = Kind.END_ARRAY;
        START_PROC = Kind.START_PROC;
        END_PROC = Kind.END_PROC;
        CHARSTRING = Kind.CHARSTRING;
        START_DICT = Kind.START_DICT;
        END_DICT = Kind.END_DICT;
    }
    
    enum Kind
    {
        NONE, 
        STRING, 
        NAME, 
        LITERAL, 
        REAL, 
        INTEGER, 
        START_ARRAY, 
        END_ARRAY, 
        START_PROC, 
        END_PROC, 
        START_DICT, 
        END_DICT, 
        CHARSTRING;
    }
}
