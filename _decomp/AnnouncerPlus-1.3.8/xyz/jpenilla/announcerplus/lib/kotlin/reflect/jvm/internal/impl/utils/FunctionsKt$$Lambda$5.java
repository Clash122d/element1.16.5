// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class FunctionsKt$$Lambda$5 implements Function1
{
    public static final FunctionsKt$$Lambda$5 INSTANCE;
    
    public FunctionsKt$$Lambda$5() {
    }
    
    static {
        INSTANCE = new FunctionsKt$$Lambda$5();
    }
    
    @Override
    public Object invoke(final Object o) {
        return DO_NOTHING$lambda$2(o);
    }
}
