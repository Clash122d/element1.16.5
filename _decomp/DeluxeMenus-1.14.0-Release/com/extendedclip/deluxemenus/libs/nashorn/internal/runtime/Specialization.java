// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.annotations.SpecializedFunction;
import java.lang.invoke.MethodHandle;

public final class Specialization
{
    private final MethodHandle mh;
    private final Class<? extends SpecializedFunction.LinkLogic> linkLogicClass;
    private final boolean isOptimistic;
    private final boolean convertsNumericArgs;
    
    public Specialization(final MethodHandle mh) {
        this(mh, false, true);
    }
    
    public Specialization(final MethodHandle mh, final boolean isOptimistic, final boolean convertsNumericArgs) {
        this(mh, null, isOptimistic, convertsNumericArgs);
    }
    
    public Specialization(final MethodHandle mh, final Class<? extends SpecializedFunction.LinkLogic> linkLogicClass, final boolean isOptimistic, final boolean convertsNumericArgs) {
        this.mh = mh;
        this.isOptimistic = isOptimistic;
        this.convertsNumericArgs = convertsNumericArgs;
        if (linkLogicClass != null) {
            this.linkLogicClass = (SpecializedFunction.LinkLogic.isEmpty(linkLogicClass) ? null : linkLogicClass);
        }
        else {
            this.linkLogicClass = null;
        }
    }
    
    public MethodHandle getMethodHandle() {
        return this.mh;
    }
    
    public Class<? extends SpecializedFunction.LinkLogic> getLinkLogicClass() {
        return this.linkLogicClass;
    }
    
    public boolean isOptimistic() {
        return this.isOptimistic;
    }
    
    public boolean convertsNumericArgs() {
        return this.convertsNumericArgs;
    }
}
