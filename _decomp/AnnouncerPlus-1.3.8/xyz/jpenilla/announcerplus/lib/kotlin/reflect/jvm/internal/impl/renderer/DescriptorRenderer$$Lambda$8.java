// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$8 implements Function1
{
    public static final DescriptorRenderer$$Lambda$8 INSTANCE;
    
    public DescriptorRenderer$$Lambda$8() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$8();
    }
    
    @Override
    public Object invoke(final Object o) {
        return SHORT_NAMES_IN_TYPES$lambda$8((DescriptorRendererOptions)o);
    }
}
