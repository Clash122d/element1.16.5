// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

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
