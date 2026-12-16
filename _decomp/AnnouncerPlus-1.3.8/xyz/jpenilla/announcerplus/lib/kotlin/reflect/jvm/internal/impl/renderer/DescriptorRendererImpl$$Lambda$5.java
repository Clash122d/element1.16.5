// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRendererImpl$$Lambda$5 implements Function1
{
    public static final DescriptorRendererImpl$$Lambda$5 INSTANCE;
    
    public DescriptorRendererImpl$$Lambda$5() {
    }
    
    static {
        INSTANCE = new DescriptorRendererImpl$$Lambda$5();
    }
    
    @Override
    public Object invoke(final Object o) {
        return functionTypeAnnotationsRenderer_delegate$lambda$1$lambda$0((DescriptorRendererOptions)o);
    }
}
