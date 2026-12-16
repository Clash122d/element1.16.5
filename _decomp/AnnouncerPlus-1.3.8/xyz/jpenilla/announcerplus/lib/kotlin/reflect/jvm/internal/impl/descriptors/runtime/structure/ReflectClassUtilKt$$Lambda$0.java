// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ReflectClassUtilKt$$Lambda$0 implements Function1
{
    public static final ReflectClassUtilKt$$Lambda$0 INSTANCE;
    
    public ReflectClassUtilKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ReflectClassUtilKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_parameterizedTypeArguments_$lambda$3((ParameterizedType)o);
    }
}
