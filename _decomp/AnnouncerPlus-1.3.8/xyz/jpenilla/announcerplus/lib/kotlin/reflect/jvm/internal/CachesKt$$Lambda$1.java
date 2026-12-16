// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class CachesKt$$Lambda$1 implements Function1
{
    public static final CachesKt$$Lambda$1 INSTANCE;
    
    public CachesKt$$Lambda$1() {
    }
    
    static {
        INSTANCE = new CachesKt$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return K_PACKAGE_CACHE$lambda$1((Class)o);
    }
}
