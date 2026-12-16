// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

class CachesKt$$Lambda$4 implements Function1
{
    public static final CachesKt$$Lambda$4 INSTANCE;
    
    public CachesKt$$Lambda$4() {
    }
    
    static {
        INSTANCE = new CachesKt$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return CACHE_FOR_GENERIC_CLASSIFIERS$lambda$4((Class)o);
    }
}
