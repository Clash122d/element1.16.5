// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.jvm.functions.Function1;

class ErasedOverridabilityCondition$$Lambda$0 implements Function1
{
    public static final ErasedOverridabilityCondition$$Lambda$0 INSTANCE;
    
    public ErasedOverridabilityCondition$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ErasedOverridabilityCondition$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return isOverridable$lambda$0((ValueParameterDescriptor)o);
    }
}
