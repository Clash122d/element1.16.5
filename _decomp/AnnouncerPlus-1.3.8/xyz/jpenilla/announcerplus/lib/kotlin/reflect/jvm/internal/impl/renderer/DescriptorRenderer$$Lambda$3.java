// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$3 implements Function1
{
    public static final DescriptorRenderer$$Lambda$3 INSTANCE;
    
    public DescriptorRenderer$$Lambda$3() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return COMPACT_WITHOUT_SUPERTYPES$lambda$3((DescriptorRendererOptions)o);
    }
}
