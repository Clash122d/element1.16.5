// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;

class DescriptorRendererOptionsImpl$$Lambda$0 implements Function1
{
    public static final DescriptorRendererOptionsImpl$$Lambda$0 INSTANCE;
    
    public DescriptorRendererOptionsImpl$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DescriptorRendererOptionsImpl$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return typeNormalizer_delegate$lambda$2((KotlinType)o);
    }
}
