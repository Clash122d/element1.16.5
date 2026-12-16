// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$4 implements Function1
{
    public static final DescriptorRenderer$$Lambda$4 INSTANCE;
    
    public DescriptorRenderer$$Lambda$4() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return COMPACT_WITH_SHORT_TYPES$lambda$4((DescriptorRendererOptions)o);
    }
}
