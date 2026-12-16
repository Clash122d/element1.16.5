// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

public abstract class Nag extends RuntimeException
{
    public static void print(final Nag nag) {
        nag.printStackTrace();
    }
    
    protected Nag(final String message) {
        super(message);
    }
}
