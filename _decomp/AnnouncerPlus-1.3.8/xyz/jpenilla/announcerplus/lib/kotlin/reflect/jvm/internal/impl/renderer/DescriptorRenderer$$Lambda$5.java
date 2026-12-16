// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$5 implements Function1
{
    public static final DescriptorRenderer$$Lambda$5 INSTANCE;
    
    public DescriptorRenderer$$Lambda$5() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$5();
    }
    
    @Override
    public Object invoke(final Object o) {
        return ONLY_NAMES_WITH_SHORT_TYPES$lambda$5((DescriptorRendererOptions)o);
    }
}
