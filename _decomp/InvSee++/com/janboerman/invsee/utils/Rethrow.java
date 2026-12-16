// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

public class Rethrow
{
    private Rethrow() {
    }
    
    public static <T extends Throwable, R> R unchecked(final Throwable t) throws T, Throwable {
        throw t;
    }
}
