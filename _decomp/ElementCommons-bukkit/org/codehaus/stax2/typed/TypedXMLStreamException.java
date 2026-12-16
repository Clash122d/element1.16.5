// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.typed;

import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;

public class TypedXMLStreamException extends XMLStreamException
{
    private static final long serialVersionUID = 1L;
    protected String mLexical;
    
    public TypedXMLStreamException(final String lexical, final String msg) {
        super(msg);
        this.mLexical = lexical;
    }
    
    public TypedXMLStreamException(final String lexical, final IllegalArgumentException rootCause) {
        super(rootCause);
        this.mLexical = lexical;
    }
    
    public TypedXMLStreamException(final String lexical, final String msg, final IllegalArgumentException rootCause) {
        super(msg, rootCause);
        this.mLexical = lexical;
    }
    
    public TypedXMLStreamException(final String lexical, final String msg, final Location location, final IllegalArgumentException rootCause) {
        super(msg, location, rootCause);
        this.mLexical = lexical;
    }
    
    public TypedXMLStreamException(final String lexical, final String msg, final Location location) {
        super(msg, location);
        this.mLexical = lexical;
    }
    
    public String getLexical() {
        return this.mLexical;
    }
}
