// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.functions.Function1;

class ReflectJavaClass$$Lambda$0 implements Function1
{
    public static final ReflectJavaClass$$Lambda$0 INSTANCE;
    
    public ReflectJavaClass$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ReflectJavaClass$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_innerClassNames_$lambda$0((Class)o);
    }
}
