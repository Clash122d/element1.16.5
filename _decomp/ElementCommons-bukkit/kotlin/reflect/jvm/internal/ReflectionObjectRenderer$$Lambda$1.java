// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.jvm.functions.Function1;

class ReflectionObjectRenderer$$Lambda$1 implements Function1
{
    public static final ReflectionObjectRenderer$$Lambda$1 INSTANCE;
    
    public ReflectionObjectRenderer$$Lambda$1() {
    }
    
    static {
        INSTANCE = new ReflectionObjectRenderer$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return renderLambda$lambda$4$lambda$3((ValueParameterDescriptor)o);
    }
}
