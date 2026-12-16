// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.errorprone.annotations.RestrictedApi;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
interface PatternCompiler
{
    @RestrictedApi(explanation = "PatternCompiler is an implementation detail of com.google.common.base", allowedOnPath = ".*/com/google/common/base/.*")
    CommonPattern compile(final String pattern);
    
    @RestrictedApi(explanation = "PatternCompiler is an implementation detail of com.google.common.base", allowedOnPath = ".*/com/google/common/base/.*")
    boolean isPcreLike();
}
