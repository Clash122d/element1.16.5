// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRendererOptionsImpl$$Lambda$1 implements Function1
{
    public static final DescriptorRendererOptionsImpl$$Lambda$1 INSTANCE;
    
    public DescriptorRendererOptionsImpl$$Lambda$1() {
    }
    
    static {
        INSTANCE = new DescriptorRendererOptionsImpl$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return defaultParameterValueRenderer_delegate$lambda$3((ValueParameterDescriptor)o);
    }
}
