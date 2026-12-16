// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class RuntimeTypeMapperKt$$Lambda$0 implements Function1
{
    public static final RuntimeTypeMapperKt$$Lambda$0 INSTANCE;
    
    public RuntimeTypeMapperKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new RuntimeTypeMapperKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_signature_$lambda$0((Class)o);
    }
}
