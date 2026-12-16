// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeParameterUpperBoundEraser$$Lambda$1 implements Function1
{
    private final TypeParameterUpperBoundEraser arg$0;
    
    public TypeParameterUpperBoundEraser$$Lambda$1(final TypeParameterUpperBoundEraser arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return getErasedUpperBound$lambda$2(this.arg$0, (TypeParameterUpperBoundEraser.DataToEraseUpperBound)o);
    }
}
