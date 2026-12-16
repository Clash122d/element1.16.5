// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.jvm.functions.Function1;

class DescriptorRendererImpl$$Lambda$3 implements Function1
{
    public static final DescriptorRendererImpl$$Lambda$3 INSTANCE;
    
    public DescriptorRendererImpl$$Lambda$3() {
    }
    
    static {
        INSTANCE = new DescriptorRendererImpl$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return renderConstructor$lambda$26((ValueParameterDescriptor)o);
    }
}
