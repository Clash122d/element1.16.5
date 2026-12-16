// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$7 implements Function1
{
    public static final DescriptorRenderer$$Lambda$7 INSTANCE;
    
    public DescriptorRenderer$$Lambda$7() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$7();
    }
    
    @Override
    public Object invoke(final Object o) {
        return FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS$lambda$7((DescriptorRendererOptions)o);
    }
}
