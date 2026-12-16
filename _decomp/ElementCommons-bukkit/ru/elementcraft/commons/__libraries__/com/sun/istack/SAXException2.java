// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack;

import org.xml.sax.SAXException;

public class SAXException2 extends SAXException
{
    private static final long serialVersionUID = -707119042406163844L;
    
    public SAXException2(final String message) {
        super(message);
    }
    
    public SAXException2(final Exception e) {
        super(e);
    }
    
    public SAXException2(final String message, final Exception e) {
        super(message, e);
    }
    
    @Override
    public Throwable getCause() {
        return this.getException();
    }
}
