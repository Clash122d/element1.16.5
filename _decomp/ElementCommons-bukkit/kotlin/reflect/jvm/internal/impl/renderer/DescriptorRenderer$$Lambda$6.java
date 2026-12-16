// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.functions.Function1;

class DescriptorRenderer$$Lambda$6 implements Function1
{
    public static final DescriptorRenderer$$Lambda$6 INSTANCE;
    
    public DescriptorRenderer$$Lambda$6() {
    }
    
    static {
        INSTANCE = new DescriptorRenderer$$Lambda$6();
    }
    
    @Override
    public Object invoke(final Object o) {
        return FQ_NAMES_IN_TYPES$lambda$6((DescriptorRendererOptions)o);
    }
}
