// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ReflectionObjectRenderer$$Lambda$0 implements Function1
{
    public static final ReflectionObjectRenderer$$Lambda$0 INSTANCE;
    
    public ReflectionObjectRenderer$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ReflectionObjectRenderer$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return renderFunction$lambda$2$lambda$1((ValueParameterDescriptor)o);
    }
}
