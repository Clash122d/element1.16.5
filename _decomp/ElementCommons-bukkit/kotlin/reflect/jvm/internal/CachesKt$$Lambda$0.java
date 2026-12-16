// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

class CachesKt$$Lambda$0 implements Function1
{
    public static final CachesKt$$Lambda$0 INSTANCE;
    
    public CachesKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new CachesKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return K_CLASS_CACHE$lambda$0((Class)o);
    }
}
