// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.functions;

public class WrongNumberArgsException extends Exception
{
    static final long serialVersionUID = -4551577097576242432L;
    
    public WrongNumberArgsException(final String argsExpected) {
        super(argsExpected);
    }
}
