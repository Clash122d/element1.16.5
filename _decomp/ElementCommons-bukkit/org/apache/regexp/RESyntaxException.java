// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.regexp;

public class RESyntaxException extends Exception
{
    public RESyntaxException(final String str) {
        super("Syntax error: " + str);
    }
}
