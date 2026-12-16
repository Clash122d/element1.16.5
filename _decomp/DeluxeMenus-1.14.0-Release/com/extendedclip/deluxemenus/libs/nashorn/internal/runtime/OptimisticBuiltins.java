// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.annotations.SpecializedFunction;

public interface OptimisticBuiltins
{
    SpecializedFunction.LinkLogic getLinkLogic(final Class<? extends SpecializedFunction.LinkLogic> clazz);
    
    boolean hasPerInstanceAssumptions();
}
