// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ValueClassAwareCaller$$Lambda$0 implements Function1
{
    public static final ValueClassAwareCaller$$Lambda$0 INSTANCE;
    
    public ValueClassAwareCaller$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ValueClassAwareCaller$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return data$lambda$5$lambda$3((ClassDescriptor)o);
    }
}
