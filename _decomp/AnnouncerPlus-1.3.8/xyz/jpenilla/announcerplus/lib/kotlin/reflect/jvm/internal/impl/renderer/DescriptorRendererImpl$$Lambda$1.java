// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorRendererImpl$$Lambda$1 implements Function1
{
    public static final DescriptorRendererImpl$$Lambda$1 INSTANCE;
    
    public DescriptorRendererImpl$$Lambda$1() {
    }
    
    static {
        INSTANCE = new DescriptorRendererImpl$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return renderTypeConstructor$lambda$6((KotlinType)o);
    }
}
