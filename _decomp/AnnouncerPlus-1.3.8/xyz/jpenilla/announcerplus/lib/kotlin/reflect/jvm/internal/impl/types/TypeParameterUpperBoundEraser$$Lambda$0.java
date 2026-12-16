// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class TypeParameterUpperBoundEraser$$Lambda$0 implements Function0
{
    private final TypeParameterUpperBoundEraser arg$0;
    
    public TypeParameterUpperBoundEraser$$Lambda$0(final TypeParameterUpperBoundEraser arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return erroneousErasedBound_delegate$lambda$0(this.arg$0);
    }
}
