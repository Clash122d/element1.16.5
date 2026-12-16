// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$1 implements Function1
{
    public static final DescriptorRenderer$$Lambda$1 INSTANCE;
    
    public DescriptorRenderer$$Lambda$1() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return COMPACT_WITH_MODIFIERS$lambda$1((DescriptorRendererOptions)o);
    }
}
