// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class CachesKt$$Lambda$3 implements Function1
{
    public static final CachesKt$$Lambda$3 INSTANCE;
    
    public CachesKt$$Lambda$3() {
    }
    
    static {
        INSTANCE = new CachesKt$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return CACHE_FOR_NULLABLE_BASE_CLASSIFIERS$lambda$3((Class)o);
    }
}
