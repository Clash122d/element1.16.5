// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.jvm.functions.Function1;

class LazyJavaStaticClassScope$$Lambda$1 implements Function1
{
    public static final LazyJavaStaticClassScope$$Lambda$1 INSTANCE;
    
    public LazyJavaStaticClassScope$$Lambda$1() {
    }
    
    static {
        INSTANCE = new LazyJavaStaticClassScope$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return computePropertyNames$lambda$3$lambda$2((MemberScope)o);
    }
}
