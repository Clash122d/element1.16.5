// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$9 implements Function1
{
    public static final DescriptorRenderer$$Lambda$9 INSTANCE;
    
    public DescriptorRenderer$$Lambda$9() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$9();
    }
    
    @Override
    public Object invoke(final Object o) {
        return DEBUG_TEXT$lambda$9((DescriptorRendererOptions)o);
    }
}
