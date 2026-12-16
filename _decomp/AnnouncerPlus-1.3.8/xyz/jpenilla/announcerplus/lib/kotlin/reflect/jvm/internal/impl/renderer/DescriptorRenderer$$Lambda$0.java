// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$0 implements Function1
{
    public static final DescriptorRenderer$$Lambda$0 INSTANCE;
    
    public DescriptorRenderer$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return WITHOUT_MODIFIERS$lambda$0((DescriptorRendererOptions)o);
    }
}
