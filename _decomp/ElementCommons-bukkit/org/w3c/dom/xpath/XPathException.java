// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.dom.xpath;

public class XPathException extends RuntimeException
{
    public short code;
    public static final short INVALID_EXPRESSION_ERR = 51;
    public static final short TYPE_ERR = 52;
    
    public XPathException(final short code, final String message) {
        super(message);
        this.code = code;
    }
}
