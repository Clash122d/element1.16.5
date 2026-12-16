// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class CommonPattern
{
    public abstract CommonMatcher matcher(final CharSequence t);
    
    public abstract String pattern();
    
    public abstract int flags();
    
    @Override
    public abstract String toString();
    
    public static CommonPattern compile(final String pattern) {
        return Platform.compilePattern(pattern);
    }
    
    public static boolean isPcreLike() {
        return Platform.patternCompilerIsPcreLike();
    }
}
