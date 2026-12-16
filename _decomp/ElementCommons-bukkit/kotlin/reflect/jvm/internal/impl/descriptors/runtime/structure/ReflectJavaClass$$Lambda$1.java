// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.functions.Function1;

class ReflectJavaClass$$Lambda$1 implements Function1
{
    public static final ReflectJavaClass$$Lambda$1 INSTANCE;
    
    public ReflectJavaClass$$Lambda$1() {
    }
    
    static {
        INSTANCE = new ReflectJavaClass$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_innerClassNames_$lambda$2((Class)o);
    }
}
