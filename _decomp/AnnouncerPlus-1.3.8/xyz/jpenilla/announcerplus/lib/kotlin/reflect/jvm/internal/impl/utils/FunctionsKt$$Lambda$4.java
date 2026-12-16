// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class FunctionsKt$$Lambda$4 implements Function1
{
    public static final FunctionsKt$$Lambda$4 INSTANCE;
    
    public FunctionsKt$$Lambda$4() {
    }
    
    static {
        INSTANCE = new FunctionsKt$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return ALWAYS_TRUE$lambda$1(o);
    }
}
