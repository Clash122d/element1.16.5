// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$10 implements Function1
{
    public static final DescriptorRenderer$$Lambda$10 INSTANCE;
    
    public DescriptorRenderer$$Lambda$10() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$10();
    }
    
    @Override
    public Object invoke(final Object o) {
        return HTML$lambda$10((DescriptorRendererOptions)o);
    }
}
