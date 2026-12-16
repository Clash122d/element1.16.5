// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

public class FunctionNotFoundException extends Exception
{
    public FunctionNotFoundException() {
        this("");
    }
    
    public FunctionNotFoundException(final String message) {
        super(message);
    }
}
