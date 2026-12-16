// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class CommonMatcher
{
    public abstract boolean matches();
    
    public abstract boolean find();
    
    public abstract boolean find(final int index);
    
    public abstract String replaceAll(final String replacement);
    
    public abstract int end();
    
    public abstract int start();
}
