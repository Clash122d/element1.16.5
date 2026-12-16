// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$2 implements Function1
{
    public static final DescriptorRenderer$$Lambda$2 INSTANCE;
    
    public DescriptorRenderer$$Lambda$2() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return COMPACT$lambda$2((DescriptorRendererOptions)o);
    }
}
