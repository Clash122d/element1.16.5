// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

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
