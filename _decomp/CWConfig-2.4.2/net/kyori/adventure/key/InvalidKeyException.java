// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.key;

public final class InvalidKeyException extends RuntimeException
{
    private static final long serialVersionUID = -5413304087321449434L;
    private final String keyNamespace;
    private final String keyValue;
    
    InvalidKeyException(final String keyNamespace, final String keyValue, final String message) {
        super(message);
        this.keyNamespace = keyNamespace;
        this.keyValue = keyValue;
    }
    
    public final String keyNamespace() {
        return this.keyNamespace;
    }
    
    public final String keyValue() {
        return this.keyValue;
    }
}
