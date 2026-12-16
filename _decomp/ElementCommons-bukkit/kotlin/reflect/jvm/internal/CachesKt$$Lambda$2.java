// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

class CachesKt$$Lambda$2 implements Function1
{
    public static final CachesKt$$Lambda$2 INSTANCE;
    
    public CachesKt$$Lambda$2() {
    }
    
    static {
        INSTANCE = new CachesKt$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return CACHE_FOR_BASE_CLASSIFIERS$lambda$2((Class)o);
    }
}
